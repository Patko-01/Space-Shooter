package nepriatelia;

import fri.shapesge.Obrazok;
import fri.shapesge.DataObrazku;
import hrac.PocitaTiky;
import prostredie.VesmirnyObjekt;
import prostredie.Strela;
import prostredie.Svet;
import vybuch.MalyVybuch;
import vybuch.VelkyVybuch;
import java.util.Random;

/**
 * Veľký nepriateľ sa objavuje v pravidelných intervaloch vždy po tom, ako sa v hre objaví 6. malý nepriateľ. Veľký
 * nepriateľ má 50 životov, kde jedna strela od lode = -1 život. Po jeho zničení sa hra vráti do pôvodného stavu, kedy
 * hráč sa pomocou lode snaží ničiť malých nepriateľov a kométy. Za zničenie Veľkého nepriateľa hráč dostane 300 skóre.
 */

public class VelkyNepriatel extends VesmirnyObjekt implements PocitaTiky {
    private final Obrazok obrazokNepriatela;
    private final ZivotyBar zivoty;
    private boolean chodPrec;
    private final Svet svet;
    private final int sirka;
    private final int vyska;
    private int pocZivotov;
    private int otocenie;
    private int osX;
    private int osY;
    private int pocTikov;

    /**
     * Nastaví potrebné atribúty a umiestni veľkého nepriateľa spolu s jeho ukazovateľom životov (ZivotyBar).
     * @param svet referencia na Svet.
     */

    public VelkyNepriatel(Svet svet) {
        this.svet = svet;
        this.chodPrec = false;
        this.pocZivotov = 50;
        this.otocenie = 1;
        this.pocTikov = 0;

        DataObrazku dataObrazkuNepriatela = new DataObrazku("./src/assets/boss/bigShip.png");
        
        this.sirka = dataObrazkuNepriatela.getSirka();
        this.vyska = dataObrazkuNepriatela.getVyska();
        
        this.osX = 350 - this.sirka / 2;
        this.osY = -this.vyska;
        
        this.obrazokNepriatela = new Obrazok(dataObrazkuNepriatela,
                                             this.osX, this.osY);
        this.zivoty = new ZivotyBar(this.pocZivotov);                                  
        this.obrazokNepriatela.zobraz();
    }

    /**
     * Metóda na kontrolu kolízií veľkého nepriateľa a ostatných objektov.
     * @param objekt referencia na VesmirnyObjekt, s ktorým kontroluje kolízie.
     */

    @Override
    public void skontrolujKolizieS(VesmirnyObjekt objekt) {
        if (objekt instanceof Bomba) {
            return;
        }
        if (objekt instanceof Strela strela) {
            if (!strela.letiOdLode()) {
                return;
            }
        }

        if (super.skontrolujKolizie(this, objekt)) {
            this.svet.pridajSkore(5);
            this.hit();

            if (objekt instanceof Strela strela) {
                new MalyVybuch(strela.getX() + strela.getSirka() / 2, strela.getY());
            }
        }
    }

    /**
     * Veľký nepriateľ sa najskôr umiestni na svoju štartovnú pozíciu a potom sa postupne hýbe z jednej strany na druhú.
     * Počas pohybu pravidelne strieľa streli smerom na Loď a okrem toho v "náhodnom čase" vypúšťa bomby.
     */

    @Override
    public void plusJedenTik() {
        this.pocTikov++;
        if (this.pocTikov % 5 == 0) {
            if (this.chodPrec) {
                if (this.osY + this.vyska >= 0) {
                    this.obrazokNepriatela.posunZvisle(-1);
                    this.osY--;
                } else {
                    this.die(false);
                }
            } else {
                if (this.pocZivotov < 1) {
                    this.svet.velkyNepriatelSaZnicil();
                    this.die(true);
                }

                if (this.osY <= 40) {
                    this.obrazokNepriatela.posunZvisle(1);
                    this.osY++;
                }

                if (this.osY >= 0) {
                    if ((this.osX + this.sirka) >= 700) {
                        this.otocenie = -1;
                    } else if (this.osX <= 0) {
                        this.otocenie = 1;
                    }

                    this.obrazokNepriatela.posunVodorovne(this.otocenie);
                    this.osX += this.otocenie;

                    if (this.osX % 70 == 0) {
                        this.svet.vytvorStrelu(this.osX + this.sirka / 2, this.osY + this.vyska / 2, false);
                    }
                    if (this.osX % 200 == 0) {
                        if (new Random().nextBoolean()) {
                            this.svet.bomba(this.osX, this.osY + this.sirka / 2);
                        }
                    }
                }
            }
            this.pocTikov = 0;
        }
    }

    /**
     * Správa, ktorú dostane od sveta, keď Veľký nepriateľ zničí Loď, aby "odišiel" za okraj obrazovky.
     */

    public void exit() {
        this.chodPrec = true;
    }

    /**
     *
     * @return šírka veľkého nepriateľa.
     */

    @Override
    public int getSirka() {
        return this.sirka;
    }

    /**
     *
     * @return výška veľkého nepriateľa.
     */

    @Override
    public int getVyska() {
        return this.vyska;
    }

    /**
     *
     * @return x súradnica.
     */

    @Override
    public int getX() {
        return this.osX;
    }

    /**
     *
     * @return y súradnica.
     */

    @Override
    public int getY() {
        return this.osY;
    }

    private void die(boolean sVybuchom) {
        if (sVybuchom) {
            new VelkyVybuch(this.osX, this.osY);
            new VelkyVybuch(this.osX + this.sirka, this.osY);
            new VelkyVybuch(this.osX + this.sirka / 2, this.osY + this.vyska);
            new VelkyVybuch(this.osX + this.sirka / 2, this.osY + this.vyska / 2);
        }

        this.obrazokNepriatela.skry();
        this.zivoty.die();
        this.svet.vymazRef(this);
    }

    private void hit() {
        this.pocZivotov--;
        this.zivoty.hit();
    }
}
