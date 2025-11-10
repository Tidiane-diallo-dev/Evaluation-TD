public class Rectangle {
    private double longueur;
    private double largeur;

    // Constructeur
    public Rectangle(double longueur, double largeur) {
        setLongueur(longueur);
        setLargeur(largeur);
    }

    // Getters
    public double getLongueur() { return longueur; }
    public double getLargeur() { return largeur; }

    // Setters (avec vérification)
    public void setLongueur(double longueur) {
        if (longueur > 0)
            this.longueur = longueur;
        else
            this.longueur = 1; // valeur par défaut
    }

    public void setLargeur(double largeur) {
        if (largeur > 0)
            this.largeur = largeur;
        else
            this.largeur = 1;
    }

    // Calcul surface
    public double surface() {
        return longueur * largeur;
    }

    // Calcul périmètre
    public double perimetre() {
        return 2 * (longueur + largeur);
    }

    // Affichage
    public void afficher() {
        System.out.println("Rectangle (" + longueur + " x " + largeur + ")");
        System.out.println("Surface = " + surface());
        System.out.println("Périmètre = " + perimetre());
    }

    // Programme principal de test
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 3);
        r1.afficher();

        r1.setLongueur(10);
        r1.setLargeur(4);
        System.out.println("\nAprès modification :");
        r1.afficher();
    }
}
