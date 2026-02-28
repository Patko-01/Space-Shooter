package vybuch;

import fri.shapesge.Obrazok;

/**
 * Táto trieda reprezentuje silno intenzívny výbuch.
 */

public class VelkyVybuch extends Vybuch {

    /**
     * Pošle správu predkovi aby vytvoril veľký výbuch.
     * @param osX x súradnica výbuchu.
     * @param osY y súradnica výbuchu.
     */

    public VelkyVybuch(int osX, int osY) {
        super(osX, osY, TypVybuchu.VELKYVYBUCH);
    }

    /**
     * Postupnosť obrázkov tvorí animáciu výbuchu.
     * @param cis konkrétny snímok animácie.
     * @param obrazok referencia na obrázok, ktorého rýchle menenie predstavuje animáciu.
     */

    @Override
    public void zmenObrazokNa(int cis, Obrazok obrazok) {
        obrazok.zmenObrazok("src/assets/round_vortex/frame" + cis + ".png");
    }
}
