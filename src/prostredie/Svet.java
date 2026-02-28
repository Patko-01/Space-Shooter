package prostredie;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import fri.shapesge.Manazer;
import hrac.*;
import nepriatelia.Bomba;
import nepriatelia.Nepriatel;
import nepriatelia.TvorcaNepriatelov;
import nepriatelia.VelkyNepriatel;
import vybuch.MalyVybuch;
import vybuch.StrednyVybuch;

/**
 * Svet ako už názov napovedá sa stará o tvorenie objektov v hre, ktoré si aj zapamätáva. Taktiež polymorfne posiela
 * správy mnohým objektom.
 */

public class Svet {
    private final ZakladneInfo zakladneInfo;
    private final KoniecHry koniecHry;
    private final Lod lod;
    private final TvorcaNepriatelov tvorcaNepriatelov;
    private final ArrayList<VesmirnyObjekt> vesmirneObjekty;
    private final ArrayList<PocitaTiky> hviezdy;
    private int poc;
    private boolean gameEnd;
    private boolean gameStop;
    private int pocetVybuchov;
    private boolean velkyNepriatelExistuje;

    /**
     * Nastaví potrebné atribúty.
     * @param menoHraca meno hráča, ktoré zadal.
     */

    public Svet(String menoHraca) {
        this.poc = 0;
        this.gameEnd = false;
        this.gameStop = false;
        this.pocetVybuchov = 3;

        this.tvorcaNepriatelov = new TvorcaNepriatelov(this);
        this.velkyNepriatelExistuje = false;

        this.vesmirneObjekty = new ArrayList<>();
        this.hviezdy = new ArrayList<>();

        this.lod = new Lod(this);
        this.vesmirneObjekty.add(this.lod);
        this.zakladneInfo = new ZakladneInfo();
        this.koniecHry = new KoniecHry(menoHraca);

        new Manazer().spravujObjekt(this);
    }

    /**
     * Riadi samotný "game loop", v pravidelných intrevaloch vytvára hviezdy a kométy, posiela polymorfne správy mnohým
     * objektom informáciu, že "nastal ďalší tik" vrátane správ pre kontrolu kolízií.
     */

    public void tik() {
        this.poc++;
        if (this.poc % 5 == 0) {
            if (this.poc % 800 == 0) {
                this.hviezdy.add(new Hviezda(new Random().nextInt(650) + 50));
                this.poc = 0;
            }
            if (!this.gameEnd) {
                this.zakladneInfo.plusJedenTik();
                this.tvorcaNepriatelov.plusJedenTik();

                if (this.poc % 200 == 0 && !this.velkyNepriatelExistuje) {
                    this.vesmirneObjekty.add(new Kometa(this));
                }
            } else {
                //Tento bol kódu je iba pre efekt, keď je Loď zničená.
                if (this.poc % 500 == 0 && !this.gameStop) {
                    this.lod.stop();

                    if (this.pocetVybuchov > 0) {
                        new MalyVybuch(this.getStredoveXLode(), this.lod.getY() + this.lod.getVyska() / 2);
                        this.pocetVybuchov--;
                    } else {
                        new StrednyVybuch(this.getStredoveXLode(), this.lod.getY() + this.lod.getVyska() / 2);
                        this.lod.vymazSa();
                        this.gameStop = true;
                    }
                }
            }
        }

        for (PocitaTiky hviezda : this.hviezdy) {
            hviezda.plusJedenTik();
        }

        for (int i = 0; i < this.vesmirneObjekty.size(); i++) {
            var jeden = this.vesmirneObjekty.get(i);
            if (jeden instanceof PocitaTiky pocitadlo) {
                pocitadlo.plusJedenTik();
            }
            for (int y = 0; y < this.vesmirneObjekty.size(); y++) {
                if (i != y) {
                    var druhy = this.vesmirneObjekty.get(y);

                    jeden.skontrolujKolizieS(druhy);
                    druhy.skontrolujKolizieS(jeden);
                }
            }
        }
    }

    /**
     *
     * @return stredovú súradnicu x Lode.
     */

    public int getStredoveXLode() {
        return this.lod.getX() + (this.lod.getSirka() / 2);
    }

    /**
     * Keď Loď dostane zásah skontroluje či už je koniec hry a pošle príslušným objektom správu o zmene situácie v hre.
     * @param zivoty počet životov Lode hráča.
     */

    public void dostalSiZasah(int zivoty) {
        this.zakladneInfo.zmenPocetZivotov(zivoty);

        if (zivoty <= 0) {
            try {
                this.koniecHry.koniec(this.zakladneInfo.getSkore());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            for (int i = 0; i < this.vesmirneObjekty.size(); i++) {
                if (this.vesmirneObjekty.get(i) instanceof VelkyNepriatel velkyNepriatel) {
                    velkyNepriatel.exit();
                }
            }
            this.gameEnd = true;
        }
    }

    /**
     * Vytvorí Strelu a zapamätá si ju v ArrayList-e.
     * @param x x súradnica streli.
     * @param y y súradnica streli.
     * @param smer smer akým strela bude letieť.
     */

    public void vytvorStrelu(int x, int y, boolean smer) {
        this.vesmirneObjekty.add(new Strela(x, y, smer, this));
    }

    /**
     * Vytvorí Bombu a zapamätá si ju v ArrayList-e.
     * @param x x súradnica bomby.
     * @param y y súradnica bomby.
     */

    public void bomba(int x, int y) {
        this.vesmirneObjekty.add(new Bomba(x, y, this));
    }

    /**
     * Vymaže referenciu na:
     * @param objekt daný objekt z ArrayList-u.
     */

    public void vymazRef(VesmirnyObjekt objekt) {
        this.vesmirneObjekty.remove(objekt);
    }

    /**
     * Správa o zmene situácie v hre, kedy "na scénu" prichádza Veľký nepriateľ. Svet prestane vytvárať kométy.
     */

    public void pridajVelkehoNepriatela() {
        this.velkyNepriatelExistuje = true;
        this.vesmirneObjekty.add(new VelkyNepriatel(this));
    }

    /**
     * Správa o zmene situácie v hre, kedy Veľký nepriateľ bol zničený a Svet sa vráti opäť do pôvodného stavu.
     */

    public void velkyNepriatelSaZnicil() {
        this.velkyNepriatelExistuje = false;
        this.tvorcaNepriatelov.mozesPridatNepriatela();
        
        this.zakladneInfo.pridajSkore(300);
    }

    /**
     * Správa od Tvorcu nepriateľov aby Svet pridal do hry malého nepriateľa.
     */

    public void pridajNepriatela() {
        this.vesmirneObjekty.add(new Nepriatel(this));
    }

    /**
     *
     * @param poc o koľko sa má zvýšiť skóre hry.
     */

    public void pridajSkore(int poc) {
        this.zakladneInfo.pridajSkore(poc);
    }
}
