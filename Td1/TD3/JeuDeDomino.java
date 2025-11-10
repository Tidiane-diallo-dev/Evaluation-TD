import java.util.ArrayList;

public class JeuDeDomino {
    private ArrayList<Domino> jeu;

    // Constructeur
    public JeuDeDomino() {
        jeu = new ArrayList<>();
    }

    // Création des 28 dominos uniques
    public void initialiser() {
        for (int i = 0; i <= 6; i++) {
            for (int j = i; j <= 6; j++) {
                if (i == j)
                    jeu.add(new DominoDouble(i)); // cas double
                else
                    jeu.add(new Domino(i, j));
            }
        }
    }

    // Afficher toutes les pièces
    public void afficherJeu() {
        for (Domino d : jeu) {
            d.afficher();
        }
    }

    // Calculer la valeur totale du jeu
    public int compterValeurTotale() {
        int somme = 0;
        for (Domino d : jeu)
            somme += d.valeur();
        return somme;
    }

    // Programme principal de test
    public static void main(String[] args) {
        JeuDeDomino jeu = new JeuDeDomino();
        jeu.initialiser();

        System.out.println("---- Jeu complet de dominos ----");
        jeu.afficherJeu();

        System.out.println("\nValeur totale du jeu : " + jeu.compterValeurTotale());
        System.out.println("Nombre total de pièces : " + jeu.jeu.size());
    }
}
