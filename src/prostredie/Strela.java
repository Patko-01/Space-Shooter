package prostredie;

import fri.shapesge.Obrazok;
import fri.shapesge.DataObrazku;
import hrac.Lod;
import hrac.PocitaTiky;
import nepriatelia.Bomba;
import nepriatelia.VelkyNepriatel;

/**
 * Streli putujú buď od Lode alebo Veľkého nepriateľa.
 */

public class Strela extends VesmirnyObjekt implements PocitaTiky {
    private final Obrazok obrazokStreli;
    private final Svet svet;
    private final int sirkaStreli;
    private final int vyskaStreli;
    
    private final boolean otocenie;
    private final int kdeStrelaX;
    private int kdeStrelaY;
    private int pocTikov;

    /**
     * Nastaví potrebné atribúti a umiestni strelu na potrebné miesto.
     * @param osX x súradnica streli.
     * @param osY y súradnica streli.
     * @param otocenie smer v ktorom bude strela letieť. False = leti od Veľkého nepriateľa, true = leti od Lode.
     * @param svet referencia na Svet.
     */

    public Strela(int osX, int osY, boolean otocenie, Svet svet) {
        this.otocenie = otocenie;
        this.pocTikov = 0;

        DataObrazku dataObrazkuStreli = new DataObrazku("./src/assets/bullet.png");
        
        this.sirkaStreli = dataObrazkuStreli.getSirka();
        this.vyskaStreli = dataObrazkuStreli.getVyska();
        
        this.obrazokStreli = new Obrazok(dataObrazkuStreli, osX - this.sirkaStreli / 2,
                                                                 osY - this.vyskaStreli / 2);
                                                             
        if (!otocenie) {
            this.obrazokStreli.zmenUhol(180);
        }
        this.obrazokStreli.zobraz();
        
        this.svet = svet;

        this.kdeStrelaX = osX;
        this.kdeStrelaY = osY;
    }

    /**
     * Riadi pohyb streli v danom smere.
     */

    @Override
    public void plusJedenTik() {
        this.pocTikov++;
        if (this.pocTikov % 7 == 0) {
            if (this.otocenie) {
                this.obrazokStreli.posunZvisle(-4);
                this.kdeStrelaY -= 4;

                if (this.kdeStrelaY < 0) {
                    this.vymaz();
                }
            } else {
                this.obrazokStreli.posunZvisle(4);
                this.kdeStrelaY += 4;

                if (this.kdeStrelaY + this.vyskaStreli > 760) {
                    this.vymaz();
                }
            }
            this.pocTikov = 0;
        }
    }

    /**
     * Metóda na kontrolu kolízií streli a ostatných objektov.
     * @param objekt referencia na VesmirnyObjekt, s ktorým kontroluje kolízie.
     */

    @Override
    public void skontrolujKolizieS(VesmirnyObjekt objekt) {
        if (objekt instanceof Strela) {
            return;
        }

        //aby sa strela neznicila o lod, ked od nej leti
        if (objekt instanceof Lod && this.letiOdLode()) {
            return;
        }

        //aby sa strela neznicila o bombu alebo nepriatela, ked od neho leti
        if (!this.letiOdLode()) {
            if (objekt instanceof VelkyNepriatel || objekt instanceof Bomba) {
                return;
            }
        }

        if (super.skontrolujKolizie(this, objekt)) {
            this.vymaz();
        }
    }

    /**
     *
     * @return akým smerom letí strela.
     */

    public boolean letiOdLode() {
        return this.otocenie;
    }

    /**
     *
     * @return x súradnica streli.
     */

    @Override
    public int getX() {
        return this.kdeStrelaX;
    }

    /**
     *
     * @return y súradnica streli.
     */

    @Override
    public int getY() {
        return this.kdeStrelaY;
    }

    /**
     *
     * @return šírka streli.
     */

    @Override
    public int getSirka() {
        return this.sirkaStreli;
    }

    /**
     *
     * @return výška streli.
     */

    @Override
    public int getVyska() {
        return this.vyskaStreli;
    }
    
    private void vymaz() {
        this.obrazokStreli.skry();
        this.svet.vymazRef(this);
    }
}
