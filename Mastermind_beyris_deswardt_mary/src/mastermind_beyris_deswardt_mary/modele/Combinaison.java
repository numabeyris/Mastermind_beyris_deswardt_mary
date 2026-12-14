/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_beyris_deswardt_mary.modele;

/**
 *
 * @author numabeyris
 */
import java.util.Random;

public class Combinaison {
    public static final String COULEURS = "RBVJOM";
    private final String code;

    /** Précondition : quatre codes normalisés et valides. */
    public Combinaison(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public String couleurA(int position) {
        return code.substring(position, position + 1);
    }

    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return saisie.replace(" ", "").toUpperCase(java.util.Locale.ROOT);
    }

    public static boolean estValide(String saisie) {
        String c = normaliser(saisie);
        if (c.length() != 4) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if (COULEURS.indexOf(c.charAt(i)) == -1) {
                return false;
            }
        }
        return true;
    }

    public static Combinaison tirer(Random hasard) {
        String c = "";
        for (int i = 0; i < 4; i++) {
            c += COULEURS.charAt(hasard.nextInt(COULEURS.length()));
        }
        return new Combinaison(c);
    }
}