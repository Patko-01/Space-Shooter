package prostredie;

import fri.shapesge.Obdlznik;
import hrac.PocitaTiky;

/**
 * Hviezdy sú malé pohybujúce biele krížiky na pozadí, ktoré služia iba pre efekt.
 */

public class Hviezda implements PocitaTiky {
    private final Obdlznik vertikalna;
    private final Obdlznik horizontalna;
    private int kdeY;
    private int pocTikov;

    /**
     * Nastaví potrebné parametre a zobrazí hviezdu.
     * @param kdeX x súradnica kde sa má hviezda zobraziť. Y súradnica je vždy na začiatku 0 keďže hviezdy idú z hornej
     *             časti obrazovky do dola.
     */

    public Hviezda(int kdeX) {
        this.kdeY = 0;
        this.pocTikov = 0;

        this.vertikalna = new Obdlznik();
        this.horizontalna = new Obdlznik();
        
        this.vertikalna.zmenFarbu("grey");
        this.horizontalna.zmenFarbu("grey");
        this.vertikalna.zmenStrany(2, 10);
        this.horizontalna.zmenStrany(10, 2);
        
        //korekcia aby sa vytvoril kríž
        this.horizontalna.posunVodorovne(-4);
        this.horizontalna.posunZvisle(4);
        
        //presun na ľavý horný roh
        this.horizontalna.posunZvisle(-60);
        this.vertikalna.posunZvisle(-60);
        this.horizontalna.posunVodorovne(-55);
        this.vertikalna.posunVodorovne(-55);
        
        this.horizontalna.posunVodorovne(kdeX);
        this.vertikalna.posunVodorovne(kdeX);
        this.horizontalna.posunZvisle(this.kdeY);
        this.vertikalna.posunZvisle(this.kdeY);
        
        this.vertikalna.zobraz();
        this.horizontalna.zobraz();
    }

    /**
     * Riadi posun hviezdy spolu s jej vymazaním keď prejde cez okraj.
     */

    @Override
    public void plusJedenTik() {
        this.pocTikov++;
        if (this.pocTikov % 15 == 0) {
            this.kdeY += 2;
            this.horizontalna.posunZvisle(2);
            this.vertikalna.posunZvisle(2);
            if (this.kdeY >= 760) {
                this.vertikalna.skry();
                this.horizontalna.skry();
            }
            this.pocTikov = 0;
        }
    }
}
