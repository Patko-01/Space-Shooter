package vybuch;

import fri.shapesge.DataObrazku;

/**
 * Enum, ktorý predstavuje 3 rôzne druhy výbuchu (a ich animácie).
 */

public enum TypVybuchu {
    MALYVYBUCH(4, 8, new DataObrazku("./src/assets/hit/explosion-f1.png")),
    STREDNYVYBUCH(3, 30, new DataObrazku("./src/assets/explosion/explosion1.png")),
    VELKYVYBUCH(1, 82, new DataObrazku("./src/assets/round_vortex/frame1.png"));

    private final int spomalenie;
    private final int pocetSnimkov;
    private final DataObrazku dataObrazkuVybuchu;

    /**
     * Nastaví potrebné atribúty.
     * @param spomalenie číselná hodnota, ktorá predstavuje ako "pomaly" sa majú meniť obrázky v animácií.
     * @param pocetSnimkov počet snímkov animácie.
     * @param dataObrazkuVybuchu data o obrázku, ktorého menenie vytvára animáciu.
     */

    TypVybuchu(int spomalenie, int pocetSnimkov, DataObrazku dataObrazkuVybuchu) {
        this.spomalenie = spomalenie;
        this.pocetSnimkov = pocetSnimkov;
        this.dataObrazkuVybuchu = dataObrazkuVybuchu;
    }

    /**
     *
     * @return spomalenie animácie.
     */

    public int getSpomalenie() {
        return this.spomalenie;
    }

    /**
     *
     * @return počet snímkov animácie.
     */

    public int getPocetSnimkov() {
        return this.pocetSnimkov;
    }

    /**
     *
     * @return data o obrázku, ktorého menenie vytvára animáciu.
     */

    public DataObrazku getDataObrazku() {
        return this.dataObrazkuVybuchu;
    }
}
