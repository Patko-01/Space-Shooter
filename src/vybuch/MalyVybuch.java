package vybuch;

import fri.shapesge.Obrazok;

/**
 * Táto trieda reprezentuje slabo intenzívny výbuch.
 */

public class MalyVybuch extends Vybuch {

    /**
     * Pošle správu predkovi aby vytvoril malý výbuch.
     * @param osX x súradnica výbuchu.
     * @param osY y súradnica výbuchu.
     */

    public MalyVybuch(int osX, int osY) {
        super(osX, osY, TypVybuchu.MALYVYBUCH);
    }

    /**
     * Postupnosť obrázkov tvorí animáciu výbuchu.
     * @param cis konkrétny snímok animácie.
     * @param obrazok referencia na obrázok, ktorého rýchle menenie predstavuje animáciu.
     */

    @Override
    public void zmenObrazokNa(int cis, Obrazok obrazok) {
        obrazok.zmenObrazok("src/assets/hit/explosion-f" + cis + ".png");
    }
}
