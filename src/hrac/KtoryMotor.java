package hrac;

/**
 * Enum, ktorý pracuje s 3 typmi motora: lavy, pravy a ziaden. Využíva sa v Lodi.
 */

public enum KtoryMotor {
    ZIADNY(false),
    LAVY(true),
    PRAVY(true);

    private final boolean funguje;
    KtoryMotor(boolean funguje) {
        this.funguje = funguje;
    }

    /**
     *
     * @return hodnotu, ktorá reprezentuje, či danný motor dokáže vykonávať činnosť.
     */

    public boolean getFunkcnost() {
        return this.funguje;
    }
}
