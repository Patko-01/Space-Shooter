package nepriatelia;

import fri.shapesge.DataObrazku;
import fri.shapesge.Obrazok;
import hrac.PocitaTiky;
import prostredie.VesmirnyObjekt;
import prostredie.Strela;
import prostredie.Svet;
import vybuch.VelkyVybuch;

/**
 * Bomby vytvára veľký nepriateľ počas súboja s ním.
 */

public class Bomba extends VesmirnyObjekt implements PocitaTiky {
    private final Obrazok obrazokBomby;
    private final Svet svet;
    private final int sirka;
    private final int vyska;
    private int bombaX;
    private int bombaY;
    private int uhol;
    private int pocTikov;

    /**
     * Nastaví potrebné parametre a umiestni bombu na správne miesto.
     * @param osX x súradnica bomby.
     * @param osY y súradnica bomby.
     * @param svet referencia na Svet.
     */

    public Bomba(int osX, int osY, Svet svet) {
        this.svet = svet;
        this.pocTikov = 0;
        this.uhol = 3;

        DataObrazku dataObrazkuBomby = new DataObrazku("./src/assets/boss/bomb.png");
        this.sirka = dataObrazkuBomby.getSirka();
        this.vyska = dataObrazkuBomby.getVyska();
        
        this.bombaX = osX + this.sirka / 2;
        this.bombaY = osY + this.vyska / 2;
        
        this.obrazokBomby = new Obrazok(dataObrazkuBomby, this.bombaX, this.bombaY);
        
        this.obrazokBomby.zobraz();
    }

    /**
     * Metóda na kontrolu kolízií bomby a ostatných objektov.
     * @param objekt referencia na VesmirnyObjekt, s ktorým kontroluje kolízie.
     */

    @Override
    public void skontrolujKolizieS(VesmirnyObjekt objekt) {
        if (objekt instanceof VelkyNepriatel) {
            return;
        }
        if (objekt instanceof Strela strela) {
            if (!strela.letiOdLode()) {
                return;
            }
        }

        if (super.skontrolujKolizie(this, objekt)) {
            if (objekt instanceof Strela) {
                this.svet.pridajSkore(20);
            }

            this.vybuch();
            this.vymazSa();
        }
    }

    /**
     * Riadi posun bomby. Bomba sa snaží zasiahnúť Loď.
     */

    @Override
    public void plusJedenTik() {
        this.pocTikov++;
        if (this.pocTikov % 8 == 0) {
            int lodX = this.svet.getStredoveXLode();

            if (this.bombaX + this.getSirka() / 2 > lodX) {
                this.obrazokBomby.posunVodorovne(-1);
                this.bombaX--;
            } else if (this.bombaX + this.getSirka() / 2 < lodX) {
                this.obrazokBomby.posunVodorovne(1);
                this.bombaX++;
            }

            this.obrazokBomby.zmenUhol(this.uhol);
            this.uhol += 3;

            this.obrazokBomby.posunZvisle(3);
            this.bombaY += 3;

            if (this.bombaY >= 760) {
                this.vymazSa();
            }
            this.pocTikov = 0;
        }
    }

    /**
     *
     * @return x súradnica bomby.
     */
    @Override
    public int getX() {
        return this.bombaX;
    }

    /**
     *
     * @return y súradnica bomby.
     */

    @Override
    public int getY() {
        return this.bombaY;
    }

    /**
     *
     * @return sirka bomby.
     */

    @Override
    public int getSirka() {
        return this.sirka;
    }

    /**
     *
     * @return vyska bomby.
     */

    @Override
    public int getVyska() {
        return this.vyska;
    }
    
    private void vymazSa() {
        this.obrazokBomby.skry();
        this.svet.vymazRef(this);
    }

    private void vybuch() {
        new VelkyVybuch(this.bombaX + this.sirka / 2, this.bombaY + this.vyska / 2);
    }
}
