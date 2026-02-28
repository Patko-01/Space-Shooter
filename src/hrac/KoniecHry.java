package hrac;

import fri.shapesge.BlokTextu;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.DataOutputStream;
import fri.shapesge.StylFontu;
import fri.shapesge.Obrazok;
import fri.shapesge.DataObrazku;

/**
 * Inštancia sa vytvorí už na začiatku hry, no využíva sa až na konci, keď skončí hra.
 */

public class KoniecHry {
    private final DataObrazku dataObrazkuSkore;
    private final Obrazok obrazokScore;
    private final File file;
    private final int pocetHracov; //v tabulke
    private final String menoHraca;
    private final String[] mena;
    private final int[] skore;

    /**
     * Konštruktor nastaví potrebné atribúty.
     * @param menoHraca meno, ktoré si zvolil hráč.
     */

    public KoniecHry(String menoHraca) {
        this.dataObrazkuSkore = new DataObrazku("./src/assets/score.png");
        this.obrazokScore = new Obrazok(this.dataObrazkuSkore);
        
        this.file = new File("./src/hrac/hraci.txt");

        this.pocetHracov = 5;
        this.menoHraca = menoHraca;
        this.mena = new String[this.pocetHracov + 1];
        this.skore = new int[this.pocetHracov + 1];
    }

    /**
     * Volá sa na konci hry, keď hráč zomrie, má za úlohu vypísať skóre a v prípade dosiahnutia nového najväčšieho skóre
     * zapísať potrebné údaje do súboru.
     * @param noveSkore skóre, ktoré hráč nahral
     * @throws IOException pri práci so súbormi.
     */

    public void koniec(int noveSkore) throws IOException {
        if (!this.file.exists() || this.file.length() == 0) {
            for (int i = 0; i < this.pocetHracov; i++) {
                this.mena[i] = "---";
                this.skore[i] = 0;
            }
        } else {
            try (var stream = new FileInputStream(this.file)) {
                var scanner = new DataInputStream(stream);

                for (int i = 0; i < this.pocetHracov; i++) {
                    this.mena[i] = scanner.readUTF();
                    this.skore[i] = scanner.readInt();
                }
            } catch (IOException e) {
                for (int i = 0; i < this.pocetHracov; i++) {
                    this.mena[i] = "---";
                    this.skore[i] = 0;
                }
            }
        }

        this.mena[this.pocetHracov] = this.menoHraca;
        this.skore[this.pocetHracov] = noveSkore;

        this.zoradenie();

        this.zobrazSkore();
        this.prepisSubor();
    }
    
    private void zobrazSkore() {
        this.obrazokScore.zmenPolohu(350 - this.dataObrazkuSkore.getSirka() / 2, 120);
        this.obrazokScore.zobraz();
        
        
        BlokTextu horneUdaje = new BlokTextu("Player             Score"); //13 medzier
        horneUdaje.zmenFont("Calibri", StylFontu.PLAIN, 30);
        horneUdaje.posunVodorovne(232);
        horneUdaje.posunZvisle(200);
        horneUdaje.zmenFarbu("amber");
        horneUdaje.zobraz();
        
        for (int i = 0; i < this.pocetHracov; i++) {
            var meno = new BlokTextu(this.mena[i]);
            var skore = new BlokTextu("" + this.skore[i]);

            this.vykresli(meno, 232, ((i + 1) * 30) + 200);
            this.vykresli(skore, 397, ((i + 1) * 30) + 200);
        }
    }

    private void vykresli(BlokTextu text, int vzdialenostY, int vzdialenostX) {
        text.zmenFarbu("white");
        text.zmenFont("Arial", StylFontu.PLAIN, 25);
        text.posunVodorovne(vzdialenostY);
        text.posunZvisle(vzdialenostX);
        text.zobraz();
    }

    private void zoradenie() {
        int noveNaj = 0;
        String noveMeno;
        
        for (int i = 0; i < this.skore.length; i++) {
            for (int j = i; j < this.skore.length; j++) {
                if (j == i) {
                    noveNaj = this.skore[i];
                    //noveMeno = this.mena[i];
                } else if (this.skore[j] > noveNaj) {
                    noveNaj = this.skore[j];
                    noveMeno = this.mena[j];
                    
                    this.skore[j] = this.skore[i];
                    this.skore[i] = noveNaj;
                    
                    this.mena[j] = this.mena[i];
                    this.mena[i] = noveMeno;
                }
            }
        }
    }
    
    private void prepisSubor() throws IOException {
        try (var stream = new FileOutputStream(this.file)) {
            var writer = new DataOutputStream(stream);

            for (int j = 0; j < this.pocetHracov; j++) {
                writer.writeUTF(this.mena[j]);
                writer.writeInt(this.skore[j]);
            }
        }
    }
}
