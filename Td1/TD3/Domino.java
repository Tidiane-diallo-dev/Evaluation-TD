public class Domino {
    private int a;
    private int b;

    // Constructeur
    public Domino(int a, int b) {
        setA(a);
        setB(b);
    }

    // Getters et Setters avec vérification
    public int getA() { return a; }
    public int getB() { return b; }

    public void setA(int a) {
        if (a >= 0 && a <= 6) this.a = a;
        else this.a = 0;
    }

    public void setB(int b) {
        if (b >= 0 && b <= 6) this.b = b;
        else this.b = 0;
    }

    // Méthode d'affichage
    public void afficher() {
        System.out.println("[" + a + "|" + b + "]");
    }

    // Somme des valeurs
    public int valeur() {
        return a + b;
    }

    // Test de compatibilité entre deux dominos
    public boolean compatible(Domino d) {
        return (this.a == d.a || this.a == d.b || this.b == d.a || this.b == d.b);
    }

    // Programme principal de test
    public static void main(String[] args) {
        Domino d1 = new Domino(2, 5);
        Domino d2 = new Domino(5, 3);

        System.out.print("Domino 1 : "); d1.afficher();
        System.out.print("Domino 2 : "); d2.afficher();

        System.out.println("Compatibles ? " + d1.compatible(d2));
        System.out.println("Valeur totale de d1 : " + d1.valeur());
    }
}
