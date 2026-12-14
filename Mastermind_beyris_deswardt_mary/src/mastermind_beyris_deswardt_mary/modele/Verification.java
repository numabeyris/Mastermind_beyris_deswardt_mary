/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_beyris_deswardt_mary.modele;

/**
 *
 * @author gusta
 */
public class Verification {

    private static void verifier(String secret, String proposition, int bp, int mp) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret), new Combinaison(proposition));
        boolean ok = r.getBienPlaces() == bp && r.getMalPlaces() == mp;
        System.out.println((ok ? "OK    " : "ERREUR") + " " + secret + " / " + proposition
                + " -> " + r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }

    public static void main(String[] args) {
        for (String s : new String[]{"r b r v", "RRRR", "RBR", "RBRVX", "R ?RV", ""}) {
            System.out.println("\"" + s + "\" : " + Combinaison.estValide(s));
        }
        verifier("RBRV", "RBRV", 4, 0);
        verifier("RBRV", "JJOO", 0, 0);
        verifier("RBRV", "RRRR", 2, 0);
        verifier("RBRV", "BRRR", 1, 2);
        verifier("RBRV", "BRVR", 0, 4);
        verifier("RBVJ", "BBOO", 1, 0);
        verifier("RRBB", "BBRR", 0, 4);
        verifier("RRRR", "RBBB", 1, 0);
        verifier("RBVJ", "RBVM", 3, 0);

        Partie p = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            p.proposer("JJOO");
        }
        System.out.println(p.getEtat() + " / " + p.getNombreEssais() + " / " + p.getSecretRevele());
    }
}
