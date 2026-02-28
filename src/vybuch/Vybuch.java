package vybuch;

import fri.shapesge.Obrazok;
import fri.shapesge.DataObrazku;
import fri.shapesge.Manazer;

/**
 * Táto trieda vytvára 3 rôzne druhy výbuchov v závislosti od svojích potomkov (a ich animácie).
 */

public abstract class Vybuch {
    private final Obrazok obrazokVybuchu;
    private final Manazer manazer;
    private final int pocetSnimkov;
    private final int spomalenie;
    private int poc;

    /**
     * Nastaví potrebné atribúty a vytvorí výbuch.
     * @param osX x súradnica výbuchu.
     * @param osY y súradnica výbuchu.
     * @param typ typ výbuchu (a jeho animácia).
     */

    public Vybuch(int osX, int osY, TypVybuchu typ) {
        this.spomalenie = typ.getSpomalenie();
        this.pocetSnimkov = typ.getPocetSnimkov();
        DataObrazku dataObrazkuVybuchu = typ.getDataObrazku();

        this.poc = this.spomalenie;

        osX -= dataObrazkuVybuchu.getSirka() / 2;
        osY -= dataObrazkuVybuchu.getVyska() / 2;

        this.obrazokVybuchu = new Obrazok(dataObrazkuVybuchu, osX, osY);

        this.manazer = new Manazer();
        this.manazer.spravujObjekt(this);

        this.obrazokVybuchu.zobraz();
    }

    /**
     * Má na starosti postupné menenie obrázkov vďaka čomu nastáva animácia.
     */

    public void tikVybuchu() {
        this.poc++;

        this.zmenObrazokNa(this.poc / this.spomalenie, this.obrazokVybuchu);

        if ((this.poc / this.spomalenie) % this.pocetSnimkov == 0) {
            this.obrazokVybuchu.skry();
            this.manazer.prestanSpravovatObjekt(this);
        }
    }

    /**
     * Postupnosť obrázkov tvorí animáciu výbuchu.
     * @param cis konkrétny snímok animácie.
     * @param obrazok referencia na obrázok, ktorého rýchle menenie predstavuje animáciu.
     */

    public abstract void zmenObrazokNa(int cis, Obrazok obrazok);
}
