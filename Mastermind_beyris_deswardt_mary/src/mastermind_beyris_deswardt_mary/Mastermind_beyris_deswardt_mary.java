/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind_beyris_deswardt_mary;

import java.util.Random;
import java.util.Scanner;
import mastermind_beyris_deswardt_mary.modele.*;

public class MainConsole {

    public static void main(String[] args) {
        boolean demo = args.length > 0 && args[0].endsWith("demo");
        Partie partie = new Partie(demo ? new Combinaison("RBRV") : Combinaison.tirer(new Random()));
        Scanner clavier = new Scanner(System.in);

        while (true) {
            afficherPlateau(partie);
            System.out.println("Essais utilisés : " + partie.getNombreEssais() + "/" + Partie.MAX_ESSAIS);
            if (partie.estTerminee()) {
                System.out.println(partie.getEtat().equals("gagnee") ? "Victoire !" : "Perdu.");
                System.out.println("Secret : " + partie.getSecretRevele());
                break;
            }
            System.out.print("Quatre couleurs parmi R B V J O M : ");
            if (!clavier.hasNextLine()) {
                break;
            }
            if (!partie.proposer(clavier.nextLine())) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
    }

    public static void afficherPlateau(Partie partie) {
        System.out.println("\nEssai  Proposition  BP  MP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            afficherLigne(i + 1, i < partie.getNombreEssais() ? partie.getEssai(i) : null);
        }
    }

    private static void afficherLigne(int numero, Essai essai) {
        String pions = "";
        for (int i = 0; i < 4; i++) {
            pions += (essai == null ? "." : essai.getProposition().couleurA(i)) + " ";
        }
        String bp = essai == null ? "-" : String.valueOf(essai.getResultat().getBienPlaces());
        String mp = essai == null ? "-" : String.valueOf(essai.getResultat().getMalPlaces());
        System.out.printf("%5d  %-11s  %2s  %2s%n", numero, pions, bp, mp);
    }
}
