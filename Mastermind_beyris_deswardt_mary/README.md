Mastermind

Jeu du Mastermind en Java, jouable en console et avec une interface graphique Swing.
Projet de Conception et Programmation Objet (CPO).

  Membres de l'équipe

|  | Prénom NOM | Identifiant GitHub |
|---|------------|--------------------|
| A | Numa BEYRIS | numabeyris |
| B | Gustave de SWARDT | Gustave-de-Swardt-epf |
| C | Romain MARY | romain-mary-epf |

---

 Le jeu

L'ordinateur cache 4 pions choisis parmi 6 couleurs (`R` rouge, `B` bleu, `V` vert, `J` jaune, `O` orange, `M` mauve). Les répétitions sont autorisées. Le joueur a 10 essais pour trouver la combinaison.

Après chaque proposition valide, l'ordinateur répond :

- BP (bien placés) : bonne couleur à la bonne position
- MP (mal placés) : bonne couleur encore disponible dans le secret, à une autre position

Exemple : secret `R B R V`, proposition `B R R R` → 1 BP, 2 MP.

La partie est gagnée avec 4 BP (même au 10ᵉ essai), et perdue après un 10ᵉ essai non gagnant. Le secret est alors révélé.

Deux interfaces partagent le même modèle métier :
- Console : saisie au clavier, plateau de 10 lignes affiché à chaque tour
- Graphique : boutons de couleur, brouillon, boutons *Retirer le dernier*, *Valider* et *Rejouer*

---

 JDK utilisé

| Élément | Version |
|---------|---------|
| JDK | JDK 26 |
| IDE | NetBeans |

---

 Instructions de lancement

 Avec NetBeans

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/numabeyris/Mastermind_beyris_deswardt_mary.git
   ```
2. Dans NetBeans : **File > Open Project** et sélectionner le dossier `Mastermind`.
3. Lancer l'une des deux interfaces avec **Run File** (`Maj+F6`) :
   - Console : `mastermind.console.MainConsole`
   - Graphique : `mastermind.ihm.MainGraphique`


 Structure du projet

```
src/mastermind/
├── modele/    Combinaison, Resultat, Evaluateur, Essai, Partie
├── console/   MainConsole
└── ihm/       MainGraphique, FenetreJeu, LigneGraphique, PionGraphique
```

