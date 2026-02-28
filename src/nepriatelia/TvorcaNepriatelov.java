package nepriatelia;

import prostredie.Svet;

/**
 * Posiela správy svetu kedy má vytvárať akého nepriateľa.
 */

public class TvorcaNepriatelov {
    private final Svet svet;
    private int pocetTikov;
    private int pocetNepriatelov;
    private boolean mozesPridat;

    /**
     * Nastaví potrebné atribúty.
     * @param svet referencia na Svet.
     */

    public TvorcaNepriatelov(Svet svet) {
        this.svet = svet;
        this.pocetTikov = 0;
        this.mozesPridat = true;
        this.pocetNepriatelov = 0;
    }

    /**
     * V závislosti od počtu "tikov", ktoré prešli od začiatku hry posiela správy Svetu aby vytváral nepriateľov.
     * Po vytvorení 6 nepriateľov následuje veľký nepriateľ, ktorý zablokuje tvorenie "malých" nepriateľov.
     */

    public void plusJedenTik() {
        this.pocetTikov++;

        if (this.pocetTikov % 1200 == 0) {
            if (this.pocetNepriatelov % 6 == 0 && this.pocetNepriatelov > 0) {
                this.svet.pridajVelkehoNepriatela();
                this.pocetNepriatelov = 0;
                this.mozesPridat = false;
            }
            if (this.mozesPridat) {
                this.svet.pridajNepriatela();
                this.pocetNepriatelov++;
            }
            this.pocetTikov = 0;
        }
    }

    /**
     * Správa, ktorú dostane od sveta, keď Loď zničí veľkého nepriateľa. TvorcaNepriatelov môže opäť vytvárať nepriateľov.
     */

    public void mozesPridatNepriatela() {
        this.mozesPridat = true;
    }
}
