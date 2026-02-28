package prostredie;

import java.util.Random;
import fri.shapesge.Obrazok;
import fri.shapesge.DataObrazku;
import hrac.PocitaTiky;
import vybuch.MalyVybuch;

/**
 * Existujú 3 druhy komét, ale mení sa iba ich rozmer a výzor. Kométy letia z hora nadol, keď narazia do Lode uberú jej
 * 1 život.
 */

public class Kometa extends VesmirnyObjekt implements PocitaTiky {
    private final Obrazok obrazokKomety;
    private final Svet svet;
    private final int kdeKometaX;
    private final int sirkaKomety;
    private final int vyskaKomety;
    private int kdeKometaY;
    private int pocTikov;

    /**
     * Nastaví potrebné atribúty a umiestni a zobrazí jednu z troch komét v náhodnej hornej časti obrazovky. X súradnica
     * je vždy násobok 25.
     * @param svet referencia na Svet.
     */

    public Kometa(Svet svet) {
        this.svet = svet;
        this.pocTikov = 0;

        Random random = new Random();
        int ktoraKometa = random.nextInt(3) + 1;

        DataObrazku dataObrazkuKomety = new DataObrazku("./src/assets/comet" + ktoraKometa + ".png");

        this.sirkaKomety = dataObrazkuKomety.getSirka();
        this.vyskaKomety = dataObrazkuKomety.getVyska();
        this.kdeKometaY = -this.vyskaKomety;
        
        this.kdeKometaX = (random.nextInt(27) * 25) + 25;
        
        this.obrazokKomety = new Obrazok(dataObrazkuKomety,
                                         this.kdeKometaX, this.kdeKometaY);
        
        this.obrazokKomety.zobraz();
    }

    /**
     * Metóda na kontrolu kolízií kométy a ostatných objektov.
     * @param objekt referencia na VesmirnyObjekt, s ktorým kontroluje kolízie.
     */

    @Override
    public void skontrolujKolizieS(VesmirnyObjekt objekt) {
        if (objekt instanceof Kometa) {
            return;
        }

        if (super.skontrolujKolizie(this, objekt)) {
            new MalyVybuch(this.kdeKometaX + this.sirkaKomety / 2, this.kdeKometaY + this.vyskaKomety);
            this.svet.pridajSkore(10);
            this.vymaz();
        }
    }

    /**
     * Riadi posun kométy spolu s jej vymazaním keď prejde cez okraj.
     */

    @Override
    public void plusJedenTik() {
        this.pocTikov++;
        if (this.pocTikov % 5 == 0) {
            this.obrazokKomety.posunZvisle(2);
            this.kdeKometaY += 2;

            if (this.kdeKometaY > 760) {
                this.vymaz();
            }
            this.pocTikov = 0;
        }
    }

    /**
     *
     * @return x súradnica kométy.
     */

    @Override
    public int getX() {
        return this.kdeKometaX;
    }

    /**
     *
     * @return y súradnica kométy.
     */

    @Override
    public int getY() {
        return this.kdeKometaY;
    }

    /**
     *
     * @return šírka kométy.
     */

    @Override
    public int getSirka() {
        return this.sirkaKomety;
    }

    /**
     *
     * @return výška kométy.
     */

    @Override
    public int getVyska() {
        return this.vyskaKomety;
    }

    private void vymaz() {
        this.obrazokKomety.skry();
        this.svet.vymazRef(this);
    }
}
