package hrac;

import fri.shapesge.BlokTextu;
import fri.shapesge.StylFontu;
import fri.shapesge.Obrazok;
import fri.shapesge.DataObrazku;

import java.util.ArrayList;

/**
 * Slúži na pamätanie si základných informácií priebehu hry, spolu s ich zobrazovaním.
 */

public class ZakladneInfo implements PocitaTiky {
    private final BlokTextu skoreText;
    private final ArrayList<Obrazok> obrazokZivoty;
    private int skore;
    private int pocetTikov;
    private int pocetCifier;
    private int pocetZivotov;

    /**
     * Nastaví potrebné atribúty a taktiež dôležité obrázky, ikony a text na správne miesto.
     */

    public ZakladneInfo() {
        this.skore = 0;
        this.pocetTikov = 0;
        this.pocetCifier = 1;
        this.pocetZivotov = 3;
        
        var dataObrazkuZivoty = new DataObrazku("./src/assets/battery.png");
        this.obrazokZivoty = new ArrayList<>();
        
        var sirkaObrazkaZivota = dataObrazkuZivoty.getSirka();
        
        for (int i = 0; i < 3; i++) {
            this.obrazokZivoty.add(new Obrazok(dataObrazkuZivoty));
            this.obrazokZivoty.get(i).zobraz();
            this.obrazokZivoty.get(i).zmenPolohu((700 - sirkaObrazkaZivota - 10) -
                                                 (i * sirkaObrazkaZivota), 40);
        }
        
        this.skoreText = new BlokTextu("0");
        
        this.skoreText.zmenFarbu("white");
        this.skoreText.zmenFont("Calibri", StylFontu.PLAIN, 30);
        this.skoreText.posunZvisle(10);
        this.skoreText.posunVodorovne(700 - 30 + 5);
 
        this.skoreText.zobraz();
    }

    /**
     *
     * @return aktuálne hráčove skóre
     */

    public int getSkore() {
        return this.skore;
    }

    /**
     * Slúži najmä na výpis skóre.
     */

    @Override
    public void plusJedenTik() {
        this.pocetTikov++;

        if (this.pocetTikov % 8 == 0) {
            this.skore++;
            this.pocetTikov = 0;
        }

        int aktualnyPocetCifier = String.valueOf(this.skore).length();

        if (aktualnyPocetCifier > this.pocetCifier) {
            this.pocetCifier++;
            this.skoreText.posunVodorovne(-15);
        }

        this.zobrazSkore();

        //Aby inštancie triedy prostredie.Hviezdy neprechádzali cez obrázky životov.
        for (int i = 0; i < 3; i++) {
            if (this.pocetZivotov > i) {
                this.obrazokZivoty.get(i).skry();
                this.obrazokZivoty.get(i).zobraz();
            }
        }
    }

    /**
     *
     * @param kolko počet, koľko skóre sa má pridať.
     */

    public void pridajSkore(int kolko) {
        this.skore += kolko;

        this.zobrazSkore();
    }

    /**
     *
     * @param pocet počet životov koľko má od tejto chvíle hráč.
     */

    public void zmenPocetZivotov(int pocet) {
        this.pocetZivotov = pocet;

        for (int i = 0; i < 3; i++) {
            if (pocet <= i) {
                this.obrazokZivoty.get(i).skry();
            }
        }
    }

    private void zobrazSkore() {
        this.skoreText.skry();
        this.skoreText.zmenText("" + this.skore);
        this.skoreText.zobraz();
    }
}
