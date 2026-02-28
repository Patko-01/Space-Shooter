package nepriatelia;

import fri.shapesge.DataObrazku;
import fri.shapesge.Obdlznik;
import fri.shapesge.Obrazok;

/**
 * Indikátor počtu životov veľkého nepriateľa.
 */

public class ZivotyBar {
    private final DataObrazku dataObrazkuZivoty;
    private final Obdlznik obdlznik;
    private final Obrazok obrazokZivoty;
    private final int pocZivotov;
    private final int sirka;
    private int x;

    /**
     * Nastaví potrebné atribúty.
     * @param pocZivotov počiatočný počet životov veľkého nepriateľa.
     */

    public ZivotyBar(int pocZivotov) {
        this.dataObrazkuZivoty = new DataObrazku("./src/assets/boss/healthBar.png");
        this.sirka = this.dataObrazkuZivoty.getSirka();
        this.obdlznik = new Obdlznik();
        
        this.obrazokZivoty = new Obrazok(this.dataObrazkuZivoty, 350 - this.sirka / 2, 5);
        this.obdlznik.zmenPolohu((350 - this.sirka / 2) + 2, 7);
        this.obdlznik.zmenStrany(this.sirka - 4, this.dataObrazkuZivoty.getVyska() - 5);
        
        this.pocZivotov = pocZivotov;
        this.x = this.sirka;
        
        this.obrazokZivoty.zobraz();
        this.obdlznik.zobraz();
    }

    /**
     * Správa, ktorú dostane od Veľkého nepriateľa keď sa zničí. Skryje ukazovateľ životov.
     */
    public void die() {
        this.obdlznik.skry();
        this.obrazokZivoty.skry();
    }

    /**
     * Správa, ktorú dostane od Veľkého nepriateľa keď dostane zásah.
     */

    public void hit() {
        this.x -= (this.sirka / this.pocZivotov);
        this.obdlznik.zmenStrany(this.x, this.dataObrazkuZivoty.getVyska() - 5);
    }
}
