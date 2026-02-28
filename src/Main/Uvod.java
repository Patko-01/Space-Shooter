package Main;

import fri.shapesge.DataObrazku;
import fri.shapesge.BlokTextu;
import fri.shapesge.StylFontu;
import fri.shapesge.Obrazok;
import fri.shapesge.Manazer;
import prostredie.Svet;

/**
 * Úvodné okno, jedná sa najmä o estetickú záležitosť.
 */

public class Uvod {
    private final DataObrazku playButtonData;
    private final DataObrazku exitButtonData;
    
    private final Obrazok playButton;
    private final Obrazok exitButton;
    private final Obrazok textField;
    
    private final Manazer manazer;
    private final Obrazok pozadie;
    
    private final BlokTextu menoText;
    
    private final String meno;

    /**
     * Nastaví potrebné atribúty. A hlavne vykreslí celé úvodné okno s tlačídlami.
     * @param meno meno hráča.
     */

    public Uvod(String meno) {
        this.meno = meno;
        
        this.pozadie = new Obrazok("./src/assets/uvod/background.png");
        this.pozadie.zmenPolohu(0, 0);
        
        this.exitButtonData = new DataObrazku("./src/assets/uvod/exitButton.png");
        this.playButtonData = new DataObrazku("./src/assets/uvod/playButton.png");
        DataObrazku dataObrazkutextField = new DataObrazku("./src/assets/uvod/textField.png");
        this.menoText = new BlokTextu(meno);
        
        this.exitButton = new Obrazok(this.exitButtonData);
        this.playButton = new Obrazok(this.playButtonData);
        this.textField = new Obrazok(dataObrazkutextField);
        
        this.textField.zmenPolohu (350 - dataObrazkutextField.getSirka() / 2, 420);
        this.menoText.zmenPolohu((350 - dataObrazkutextField.getSirka() / 2) + 15, 465);
        this.playButton.zmenPolohu (350 - this.playButtonData.getSirka() / 2, 500);
        this.exitButton.zmenPolohu (350 - this.playButtonData.getSirka() / 2,
                                    500 + this.exitButtonData.getVyska() + 2);
                                    
        this.menoText.zmenFarbu("white");
        this.menoText.zmenFont("Calibri", StylFontu.PLAIN, 40);
        
        this.pozadie.zobraz();
        this.textField.zobraz();
        this.playButton.zobraz();
        this.exitButton.zobraz();
        this.menoText.zobraz();
        
        this.manazer = new Manazer();
        this.manazer.spravujObjekt(this);
    }

    /**
     *
     * @param x súradnica "kliknutia" myšky
     * @param y súradnica "kliknutia" myšky
     * Na základe týchto parametrov sa určí miesto kliku. Hráč mohol kliknúť buď na tlačídlo "exit" (koniec hry), "start"
     * (spustenie hry) alebo mimo.
     */

    public void vyberSuradnice(int x, int y) {
        //podmienka pre klik na tlacidla, obe maju rovnaku sirku
        if (x >= 232 && x <= 232 + this.playButtonData.getSirka()) {
            if (y >= 500 && y <= 500 + this.playButtonData.getVyska()) {
                this.pozadie.skry();
                this.menoText.skry();
                this.textField.skry();
                this.exitButton.skry();
                this.playButton.skry();
                
                new Svet(this.meno);
                this.manazer.prestanSpravovatObjekt(this);
            } else if (y >= 572 && y <= 572 + this.exitButtonData.getVyska()) {
                System.exit(0);
            }
        }
    }
}
