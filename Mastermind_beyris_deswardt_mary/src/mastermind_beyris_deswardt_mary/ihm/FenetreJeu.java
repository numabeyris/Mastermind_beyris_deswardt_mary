/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_beyris_deswardt_mary.ihm;

/**
 *
 * @author numabeyris
 */
import java.awt.*;
import javax.swing.*;
import mastermind.modele.*;

public class FenetreJeu extends JFrame {
    private final boolean demonstration;
    private Partie partie;
    private final StringBuilder brouillon = new StringBuilder();
    private final LigneGraphique[] lignes = new LigneGraphique[Partie.MAX_ESSAIS];
    private final PionGraphique[] apercu = new PionGraphique[4];
    private final JButton[] boutonsCouleur = new JButton[Combinaison.COULEURS.length()];

    private JPanel zonePlateau, zoneCouleurs, zoneBrouillon;
    private JLabel lblEtat, lblSecret;
    private JButton btnRetirer, btnValider, btnRejouer;

    public FenetreJeu() {
        this(false);
    }

    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;
        initComponents();
        construireComposants();
        nouvellePartie();
        pack();
        setLocationRelativeTo(null);
    }