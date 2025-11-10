public class DominoDouble extends Domino {

    // Constructeur : impose a = b
    public DominoDouble(int valeur) {
        super(valeur, valeur);
    }

    // Redéfinition de la méthode afficher()
    @Override
    public void afficher() {
        System.out.println("Double : [" + getA() + "|" + getB() + "]");
    }

    // Redéfinition de valeur() (facultatif)
    @Override
    public int valeur() {
        return getA() * 2;
    }

    // Test
    public static void main(String[] args) {
        DominoDouble d = new DominoDouble(6);
        d.afficher();
        System.out.println("Valeur = " + d.valeur());
    }
}
