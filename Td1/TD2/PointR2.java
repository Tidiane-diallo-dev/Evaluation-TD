public class PointR2 {
    private double x;
    private double y;

    // Constructeur
    public PointR2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Méthode d'affichage
    public void afficher() {
        System.out.println("(" + x + ", " + y + ")");
    }

    // Déplacer le point
    public void deplacer(double dx, double dy) {
        x += dx;
        y += dy;
    }

    // Calculer la distance entre deux points
    public double distance(PointR2 p) {
        double dx = p.x - this.x;
        double dy = p.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // Programme principal pour tester
    public static void main(String[] args) {
        PointR2 p1 = new PointR2(2, 3);
        PointR2 p2 = new PointR2(5, 7);

        System.out.print("Point 1 : "); p1.afficher();
        System.out.print("Point 2 : "); p2.afficher();

        System.out.println("Distance = " + p1.distance(p2));

        p1.deplacer(1, -1);
        System.out.print("Après déplacement de p1 : "); p1.afficher();
    }
}
