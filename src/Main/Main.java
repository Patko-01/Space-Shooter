package Main;

import javax.swing.JOptionPane;

/**
 * Hlavná trieda, v ktorej sa spúšťa hra.
 */

public class Main {
    /**
     * Main metóda. Hráč zadáva svoje meno, ktoré musí spĺňať určité základne podmienky.
     * @param args pole String-ov.
     */
    public static void main (String[] args) {
        boolean spravne = false;
        
        String text = null;
        
        while (!spravne) {
            text = JOptionPane.showInputDialog(null, "Please enter your name");
            if (text != null) {
                if (text.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter correct name!");
                } else if (Main.maMedzeru(text)) {
                    JOptionPane.showMessageDialog(null, "Whitespaces are not allowed!");
                } else if (text.length() > 10) {
                    JOptionPane.showMessageDialog(null, "Please enter name with length less than 10!");
                } else {
                    spravne = true;
                }
            }
        }
        new Uvod(text);
    }

    private static boolean maMedzeru(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                return true;
            }
        }
        return false;
    }
}