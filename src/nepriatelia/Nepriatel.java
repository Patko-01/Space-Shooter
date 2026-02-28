package nepriatelia;

import fri.shapesge.Obrazok;
import fri.shapesge.DataObrazku;
import hrac.Lod;
import hrac.PocitaTiky;
import prostredie.*;
import vybuch.MalyVybuch;
import vybuch.StrednyVybuch;

import java.util.Random;

/**
 * Inštancie triedy nepriatelia.Nepriatel sú v mojej hre nepriateľské lode (inak nazývaný malý nepriateľ),
 * ktoré sa snažia naraziť do lode a zneškodniť ju tak. Hráč vždy "bojuje" iba s jedným
 * nepriateľom, nikdy ich nie je viacej naraz.
 */

public class Nepriatel extends VesmirnyObjekt implements PocitaTiky {
    private final DataObrazku dataObrazkuNepriatela;
    private final Obrazok obrazokNepriatela;
    private final Svet svet;
    private int nepriatelX;
    private int nepriatelY;
    private int otocenie;
    private int zivoty;
    private int pocTikov;

    /**
     * Nastaví potrebné atribúty a umiestni nepriateľa buď na ľavý, alebo pravý okraj obrazovky.
     * @param svet referencia na Svet.
     */

    public Nepriatel(Svet svet) {
        this.svet = svet;
        this.otocenie = 1;
        this.pocTikov = 0;
        this.zivoty = 4;
        
        this.dataObrazkuNepriatela = new DataObrazku("./src/assets/suicideShip.png");
        
        boolean kdeSpawn = new Random().nextBoolean();
        
        if (kdeSpawn) {
            this.nepriatelX = -this.dataObrazkuNepriatela.getSirka();
        } else {
            this.nepriatelX = 700;
        }
        
        this.nepriatelY = -this.dataObrazkuNepriatela.getVyska();
        
        this.obrazokNepriatela = new Obrazok(this.dataObrazkuNepriatela,
                                             this.nepriatelX, this.nepriatelY);
        
        this.obrazokNepriatela.zobraz();
    }

    /**
     * Metóda na kontrolu kolízií nepriateľa a ostatných objektov.
     * @param objekt referencia na VesmirnyObjekt, s ktorým kontroluje kolízie.
     */

    @Override
    public void skontrolujKolizieS(VesmirnyObjekt objekt) {
        if (objekt instanceof Kometa) {
            return;
        }

        if (super.skontrolujKolizie(this, objekt)) {
            this.svet.pridajSkore(100);
            new MalyVybuch(this.nepriatelX + this.getSirka() / 2, this.nepriatelY + this.getVyska());
            this.die(false);

            if (objekt instanceof Lod) {
                this.die(true);
            }
        }
    }

    /**
     * Riadi posun nepriateľa, ktorý sa na začiatku pohybuje z jednej strany na druhú a po ceste naráža do komét čím ich
     * ničí. Neskôr od určitej výšky sa cielene "snaží" nabúrať do lode.
     */

    @Override
    public void plusJedenTik() {
        this.pocTikov++;
        if (this.pocTikov % 8 == 0) {
            if (this.nepriatelY >= 300) {
                int lodX = this.svet.getStredoveXLode();

                if (this.nepriatelX + this.getSirka() / 2 < lodX) {
                    this.nepriatelX++;
                    this.obrazokNepriatela.posunVodorovne(1);
                } else if (this.nepriatelX + this.getSirka() / 2 > lodX) {
                    this.nepriatelX--;
                    this.obrazokNepriatela.posunVodorovne(-1);
                }

                if (this.nepriatelY >= 760) {
                    this.die(true);
                }
            } else {
                if (this.nepriatelX > (400 - this.getSirka() / 2)) {
                    this.otocenie = -1;
                } else if (this.nepriatelX < (this.getSirka() / 2 + 100)) {
                    this.otocenie = 1;
                }

                this.nepriatelX += (5 * this.otocenie);
                this.obrazokNepriatela.posunVodorovne(5 * this.otocenie);
            }

            this.nepriatelY += 2;
            this.obrazokNepriatela.posunZvisle(2);
            this.pocTikov = 0;
        }
    }

    /**
     *
     * @return x súradnicu nepriateľa.
     */

    @Override
    public int getX() {
        return this.nepriatelX;
    }

    /**
     *
     * @return y súradnicu nepriateľa.
     */

    @Override
    public int getY() {
        return this.nepriatelY;
    }

    /**
     *
     * @return sirku nepriateľa.
     */

    @Override
    public int getSirka() {
        return this.dataObrazkuNepriatela.getSirka();
    }

    /**
     *
     * @return vysku nepriateľa.
     */

    @Override
    public int getVyska() {
        return this.dataObrazkuNepriatela.getVyska();
    }
    
    private void die(boolean uplneDead) {
        this.zivoty--;
        
        if (uplneDead || this.zivoty <= 0) {
            if (this.nepriatelY < 760) {
                new StrednyVybuch(this.nepriatelX + this.dataObrazkuNepriatela.getSirka() / 2,
                                  this.nepriatelY + this.dataObrazkuNepriatela.getVyska() / 2);
            }

            this.obrazokNepriatela.skry();
            this.svet.vymazRef(this);
        }
    }
}
