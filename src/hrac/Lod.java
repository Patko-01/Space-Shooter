package hrac;

import fri.shapesge.Obrazok;
import fri.shapesge.DataObrazku;
import fri.shapesge.Manazer;
import nepriatelia.Nepriatel;
import prostredie.Kometa;
import prostredie.Svet;
import prostredie.VesmirnyObjekt;
import prostredie.Strela;
import vybuch.MalyVybuch;

/**
 * Loď, ktorú hráč ovláda počas celej hry, dokáže sa ovládať aj sama pomocou autopilota.
 * Loď má 3 životy, no Nepriateľ ju zničí na jednu ranu, keď do nej narazí.
 */

public class Lod extends VesmirnyObjekt implements PocitaTiky {
    private final Obrazok hlavnyPlamen;
    private final Obrazok bocnyPlamenLavy;
    private final Obrazok bocnyPlamenPravy;
    private final Obrazok obrazokLode;
    private final Manazer manazer;
    private final Svet svet;
    private final int vyskaLode;
    private final int sirkaLode;
    private final int spomalenieMotory;
    private int pocPreBocne;
    private boolean mozesHybat;
    private boolean zobrazena;
    private int lodX;
    private int nastaveneX;
    private int lodY;
    private int poc;
    private int botPoc;
    private final int spomalenie;
    private boolean motorFunguje;
    private KtoryMotor motor;
    private boolean nesmrtelnost;
    private int zivoty;
    private boolean autoPilot;
    private final Obrazok obrAutoPilot;
    private boolean niciaciMod;
    private int casDoSmrtelnosti;

    /**
     * Nastaví potrebné atribúty a obrázky motorov.
     * @param svet referencia na Svet
     */

    public Lod(Svet svet) {
        this.svet = svet;
        this.zivoty = 3;
        this.casDoSmrtelnosti = 208;
        this.motorFunguje = true;
        this.niciaciMod = false;
        this.autoPilot = false;

        DataObrazku dataObrazku = new DataObrazku("./src/assets/lod/spaceShip.png");
        DataObrazku dataObrazku1 = new DataObrazku("./src/assets/lod/autoPilot.png");
        DataObrazku dataObrazku2 = new DataObrazku("./src/assets/lod/animacieLod/hlavny/flame1.png");
        DataObrazku dataObrazku3 = new DataObrazku("./src/assets/lod/animacieLod/bocny/flame1.png");
        
        this.vyskaLode = dataObrazku.getVyska();
        this.sirkaLode = dataObrazku.getSirka();
        this.lodX = 350 - this.sirkaLode / 2;
        
        this.zobrazena = true;
        this.mozesHybat = true;
        this.nesmrtelnost = false;

        this.lodY = 710; //pociatocny spawn, potom sa pomaly nastavi na 620

        this.nastaveneX = this.lodX;
        
        this.obrazokLode = new Obrazok(dataObrazku);
        this.obrAutoPilot = new Obrazok(dataObrazku1);
        this.hlavnyPlamen = new Obrazok(dataObrazku2);
        this.bocnyPlamenLavy = new Obrazok(dataObrazku3);
        this.bocnyPlamenPravy = new Obrazok(dataObrazku3);

        this.posunVsetko();

        this.obrAutoPilot.zmenPolohu(620, 660);
        this.bocnyPlamenPravy.zmenUhol(195);
        this.bocnyPlamenLavy.zmenUhol(-15);

        this.obrazokLode.zobraz();

        this.spomalenie = 70;
        this.poc = this.spomalenie - 1;
        this.botPoc = 0;

        this.spomalenieMotory = 3;
        this.pocPreBocne = this.spomalenieMotory - 1;
        this.motor = KtoryMotor.ZIADNY;

        this.manazer = new Manazer();
        this.manazer.spravujObjekt(this);
    }

    /**
     * Je volaná v pravidelných intervaloch v triede Svet. Stará sa o plynulý pohyb lode do strán (postupne spomalený
     * pohyb). Pohyb lode z hora nadol ako simulácia nárazu. Rieši spúšťanie animácií a posun všetkých komponentov.
     */

    @Override
    public void plusJedenTik() {
        this.poc++;
        if (this.poc % 8 == 0) {
            if (this.nesmrtelnost) {
                this.casDoSmrtelnosti--;

                if (this.casDoSmrtelnosti < 1) {
                    this.nesmrtelnost = false;
                    this.casDoSmrtelnosti = 208;
                }
            }
            int rozdiel = Math.abs(this.nastaveneX - this.lodX);

            if (this.nastaveneX > this.lodX) {
                if (rozdiel > 20) {
                    this.lodX += 5;
                }
                this.lodX++;
            } else if (this.nastaveneX < this.lodX) {
                if (rozdiel > 20) {
                    this.lodX -= 5;
                }
                this.lodX--;
            }
            if (this.poc % 32 == 0) {
                if (this.nesmrtelnost || !this.mozesHybat) {
                    this.lodY += 1;
                    this.posunVsetko();
                    this.blik(false);
                } else {
                    if (this.lodY > 620) {
                        this.lodY -= 1;
                    }
                    this.blik(true);
                }
            }
            if (this.niciaciMod && this.autoPilot) {
                if (this.poc % 128 == 0) {
                    this.aktivuj();
                }
            }

            if (this.motorFunguje) {
                this.hlavnyPlamen.zmenObrazok("./src/assets/lod/animacieLod/hlavny/flame" + this.poc / this.spomalenie + ".png");
            }

            if (this.motor.getFunkcnost()) {
                this.pocPreBocne++;

                if (this.motor == KtoryMotor.PRAVY) {
                    this.bocnyPlamenPravy.zobraz();
                    this.bocnyPlamenPravy.zmenObrazok("./src/assets/lod/animacieLod/bocny/flame" + this.pocPreBocne / this.spomalenieMotory + ".png");
                    this.bocnyPlamenPravy.zmenUhol(195);
                } else if (this.motor == KtoryMotor.LAVY) {
                    this.bocnyPlamenLavy.zobraz();
                    this.bocnyPlamenLavy.zmenObrazok("./src/assets/lod/animacieLod/bocny/flame" + this.pocPreBocne / this.spomalenieMotory + ".png");
                    this.bocnyPlamenLavy.zmenUhol(-15);
                }

                if (this.pocPreBocne / this.spomalenieMotory >= 9) {
                    this.pocPreBocne = this.spomalenieMotory - 1;
                    this.motor = KtoryMotor.ZIADNY;
                }
            } else {
                this.bocnyPlamenLavy.skry();
                this.bocnyPlamenPravy.skry();
            }

            if (this.poc / this.spomalenie >= 9) {
                this.poc = this.spomalenie - 1;
            }
            this.posunVsetko();
        }
    }

    /**
     * Metóda na kontrolu kolízií s ostatnými objektami. Taktiež obsahuje algoritmus na automatické ovládanie
     * lode, sa volá v pravidelných intrevaloch a tiež obsahuje
     * @param objekt z ktorého si vie vyčítať všetky potrebné informácie, keďže je to referencia na VesmirnyObjekt, s
     *               ktorým kontroluje kolízie.
     * Algoritmus na automatické ovládanie sa skladá z dvoch režimov. V prvom režime, keď je objekt vzdialený do 80px je
     * v "aktívnom" móde, kedy sa snaží zničiť úplne všetko (okrem Streli). Keď je objekt vzdiadelný do 50px je "pasívnom"
     * móde, kedy sa uhýba.
     */

    @Override
    public void skontrolujKolizieS(VesmirnyObjekt objekt) {
        if (this.nesmrtelnost) {
            return;
        }
        if (objekt instanceof Strela strela) {
            if (strela.letiOdLode()) {
                return;
            } else {
                this.niciaciMod = true;
            }
        }

        if (this.autoPilot && this.mozesHybat) {
            if (this.niciaciMod) {
                if (this.nastaveneX >= 568) {
                    this.nastaveneX = 568;
                } else if (this.nastaveneX <= 43) {
                    this.nastaveneX = 43;
                }
            }
            if (objekt instanceof Kometa) {
                this.niciaciMod = false;
            }

            int skenRadius = 25;

            int stredLode = this.lodX + (this.sirkaLode / 2);
            int stredNepriatela = objekt.getX() + (objekt.getSirka() / 2);
            if (objekt.getX() + objekt.getSirka() >= this.lodX - skenRadius && objekt.getX() <= this.lodX + this.sirkaLode + skenRadius) {
                if (objekt.getY() + objekt.getVyska() >= this.lodY - 80 && objekt.getY() + objekt.getVyska() < this.lodY - 50 && !(objekt instanceof Strela)) {
                    if (!(objekt.getY() + objekt.getVyska() >= this.lodY && objekt.getY() <= this.lodY + this.vyskaLode)) {
                        if (stredNepriatela > stredLode) {
                            if (this.nastaveneX + this.sirkaLode < 700 - 25) {
                                this.nastaveneX += skenRadius;
                                this.motor = KtoryMotor.LAVY;
                            }
                        } else if (stredNepriatela < stredLode) {
                            if (this.nastaveneX > 25) {
                                this.nastaveneX -= skenRadius;
                                this.motor = KtoryMotor.PRAVY;
                            }
                        }
                    }

                    this.botPoc++;
                    if (this.botPoc > 30) {
                        this.aktivuj();
                        this.botPoc = 0;
                    }
                } else if (objekt.getY() + objekt.getVyska() >= this.lodY - 50 && objekt.getY() <= this.lodY + this.vyskaLode + objekt.getVyska()) {
                    if (stredNepriatela > stredLode) {
                        if (this.nastaveneX > 25) {
                            if (stredNepriatela - (objekt.getSirka() / 2) - skenRadius <= this.lodX + this.sirkaLode) {
                                this.nastaveneX -= skenRadius;
                                this.motor = KtoryMotor.PRAVY;
                            }
                        }
                    } if (stredNepriatela <= stredLode) {
                        if (this.nastaveneX + this.sirkaLode < 700 - 25) {
                            if (stredNepriatela + (objekt.getSirka() / 2) + skenRadius >= this.lodX) {
                                this.nastaveneX += skenRadius;
                                this.motor = KtoryMotor.LAVY;
                            }
                        }
                    }
                }
            }
        }

        if (super.skontrolujKolizie(this, objekt)) {
            this.nesmrtelnost = true;
            this.zivoty--;
            this.svet.dostalSiZasah(this.zivoty);

            if (objekt instanceof Strela strela) {
                new MalyVybuch(strela.getX() + strela.getSirka() / 2, strela.getY() + strela.getVyska() / 2);
            } else if (objekt instanceof Nepriatel) {
                this.stop();
                this.svet.dostalSiZasah(0);
            }
        }
    }

    /**
     * Nastaví smer pohybu lode do prava. Loď sa následne začne postupne spomaleným pohybom posúvať do prava.
     */

    public void posunVpravo() {
        if (this.nastaveneX + this.sirkaLode < 700 - 25 && this.mozesHybat) {
            this.nastaveneX += 25;
            this.motor = KtoryMotor.LAVY;
            this.autoPilot = false;
            this.obrAutoPilot.skry();
        }
    }

    /**
     * Nastaví smer pohybu lode do ľava. Loď sa následne začne postupne spomaleným pohybom posúvať do ľava.
     */

    public void posunVlavo() {
        if (this.nastaveneX > 25 && this.mozesHybat) {
            this.nastaveneX -= 25;
            this.motor = KtoryMotor.PRAVY;
            this.autoPilot = false;
            this.obrAutoPilot.skry();
        }
    }

    /**
     * Ak loď nie je zničená tak dokáže strieľať. Samotné streli však vytvára svet.
     */

    public void aktivuj() {
        if (this.mozesHybat) {
            this.svet.vytvorStrelu(this.lodX + (this.sirkaLode / 2), this.lodY, true);
        }
    }

    /**
     *
     * @return x súradnica lode.
     */

    @Override
    public int getX() {
        return this.lodX;
    }

    /**
     *
     * @return y súradnica lode.
     */

    @Override
    public int getY() {
        return this.lodY;
    }

    /**
     *
     * @return vyska lode.
     */

    @Override
    public int getVyska() {
        return this.vyskaLode;
    }

    /**
     *
     * @return sirka lode.
     */

    @Override
    public int getSirka() {
        return this.sirkaLode;
    }

    /**
     * Vymaze lod a všetky jej komponenty (motory) a pošle správu svetu aby si nemusel pamätať referenciu na lod.
     */

    public void vymazSa() {
        this.hlavnyPlamen.skry();
        this.obrazokLode.skry();
        this.manazer.prestanSpravovatObjekt(this);
        this.svet.vymazRef(this);
    }

    /**
     * Prepína medzi módami autopilota (zapnutý/vypnutý).
     */

    public void autoPilot() {
        if (this.autoPilot) {
            this.autoPilot = false;
            this.obrAutoPilot.skry();
        } else {
            this.autoPilot = true;
            this.obrAutoPilot.zobraz();
        }
    }

    /**
     * Znemožní pohyb lode.
     */

    public void stop() {
        this.mozesHybat = false;
        this.obrAutoPilot.skry();
    }

    private void posunVsetko() {
        this.obrazokLode.zmenPolohu(this.lodX, this.lodY);
        this.hlavnyPlamen.zmenPolohu(this.lodX + 17, this.lodY + this.vyskaLode);
        this.bocnyPlamenLavy.zmenPolohu(this.lodX - (this.sirkaLode / 2) + 4, this.lodY + 45);
        this.bocnyPlamenPravy.zmenPolohu(this.lodX + this.sirkaLode - 3, this.lodY + 45);
    }

    private void blik(boolean poslednyBlik) {
        if (poslednyBlik) {
            this.zobrazena = false;
            this.motorFunguje = true;
            this.hlavnyPlamen.zobraz();
        } else {
            this.motorFunguje = false;
            this.hlavnyPlamen.skry();
        }

        if (this.zobrazena) {
            this.zobrazena = false;
            this.obrazokLode.skry();
        } else {
            this.zobrazena = true;
            this.obrazokLode.zobraz();
        }
    }
}
