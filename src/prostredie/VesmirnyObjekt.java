package prostredie;

/**
 * Predok mnohých objektov, potomkovia medzi sebou kontrolujú kolízie.
 */

public abstract class VesmirnyObjekt {
    /**
     * Metóda na kontrolu "kolízie" dvoch potomkov tejto triedy.
     * @param prvy prvý z dvojice objektov.
     * @param druhy druhý z dvojice objektov.
     * @return logická hodnota či nastala hodnota alebo nie. True = nastala kolízia, false = nenastala kolízia.
     */
    public boolean skontrolujKolizie(VesmirnyObjekt prvy, VesmirnyObjekt druhy) {
        return this.hitBoxX(prvy.getX(), druhy.getX(), prvy.getSirka(), druhy.getSirka()) &&
                this.hitBoxY(prvy.getY(), druhy.getY(), prvy.getVyska(), druhy.getVyska());
    }
    private boolean hitBoxX(int prvyObjX, int druhyObjX, int firstObjSirka, int druhyObjSirka) {
        return (prvyObjX <= (druhyObjX + druhyObjSirka)) && ((prvyObjX + firstObjSirka) >= druhyObjX);
    }

    private boolean hitBoxY(int prvyObjY, int druhyObjY, int prvyObjVyska, int druhyObjVyska) {
        return (prvyObjY <= (druhyObjY + druhyObjVyska)) && ((prvyObjY + prvyObjVyska) >= druhyObjY);
    }

    /**
     *
     * @return x súradnica objektu.
     */

    public abstract int getX();

    /**
     *
     * @return y súradnica objektu.
     */

    public abstract int getY();

    /**
     *
     * @return šírka objektu.
     */

    public abstract int getSirka();

    /**
     *
     * @return výška objektu.
     */

    public abstract int getVyska();

    /**
     * Abstraktná metóda pre kontrolu kolízií.
     * @param objekt s akým objektom sa má vykonať kontrola.
     */

    public abstract void skontrolujKolizieS(VesmirnyObjekt objekt);
}
