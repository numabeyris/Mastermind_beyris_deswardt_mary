/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_beyris_deswardt_mary.ihm;

public class MainGraphique {

    public static void main(String[] args) {
        boolean demo = args.length > 0 && args[0].endsWith("demo");
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(demo).setVisible(true));
    }
}

