package vybuch;

import fri.shapesge.Obrazok;

/**
 * Táto trieda reprezentuje stredne intenzívny výbuch.
 */

public class StrednyVybuch extends Vybuch {

    /**
     * Pošle správu predkovi aby vytvoril stredný výbuch.
     * @param osX x súradnica výbuchu.
     * @param osY y súradnica výbuchu.
     */

    public StrednyVybuch(int osX, int osY) {
        super(osX, osY, TypVybuchu.STREDNYVYBUCH);
    }

    /**
     * Postupnosť obrázkov tvorí animáciu výbuchu.
     * @param cis konkrétny snímok animácie.
     * @param obrazok referencia na obrázok, ktorého rýchle menenie predstavuje animáciu.
     */

    @Override
    public void zmenObrazokNa(int cis, Obrazok obrazok) {
        obrazok.zmenObrazok("src/assets/explosion/explosion" + cis + ".png");
    }
}
