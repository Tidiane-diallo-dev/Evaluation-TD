public class Noeud {
    int valeur;
    Noeud gauche;
    Noeud droite;

    // Constructeur
    public Noeud(int valeur) {
        this.valeur = valeur;
        this.gauche = null;
        this.droite = null;
    }

    // Insérer une nouvelle valeur (récursif)
    public void inserer(int v) {
        if (v < this.valeur) {
            if (gauche == null)
                gauche = new Noeud(v);
            else
                gauche.inserer(v);
        } else if (v > this.valeur) {
            if (droite == null)
                droite = new Noeud(v);
            else
                droite.inserer(v);
        }
    }

    // Rechercher une valeur (récursif)
    public boolean rechercher(int v) {
        if (v == this.valeur) return true;
        if (v < this.valeur && gauche != null) return gauche.rechercher(v);
        if (v > this.valeur && droite != null) return droite.rechercher(v);
        return false;
    }

    // Parcours infixe (Gauche - Racine - Droite)
    public void parcoursInfixe() {
        if (gauche != null) gauche.parcoursInfixe();
        System.out.print(valeur + " ");
        if (droite != null) droite.parcoursInfixe();
    }

    // Parcours préfixe (Racine - Gauche - Droite)
    public void parcoursPrefixe() {
        System.out.print(valeur + " ");
        if (gauche != null) gauche.parcoursPrefixe();
        if (droite != null) droite.parcoursPrefixe();
    }

    // Parcours postfixe (Gauche - Droite - Racine)
    public void parcoursPostfixe() {
        if (gauche != null) gauche.parcoursPostfixe();
        if (droite != null) droite.parcoursPostfixe();
        System.out.print(valeur + " ");
    }

    // Programme de test
    public static void main(String[] args) {
        Noeud racine = new Noeud(8);
        racine.inserer(3);
        racine.inserer(10);
        racine.inserer(1);
        racine.inserer(6);
        racine.inserer(14);
        racine.inserer(4);
        racine.inserer(7);
        racine.inserer(13);

        System.out.print("Parcours infixe : ");
        racine.parcoursInfixe();

        System.out.print("\nParcours préfixe : ");
        racine.parcoursPrefixe();

        System.out.print("\nParcours postfixe : ");
        racine.parcoursPostfixe();

        System.out.println("\nRechercher 6 : " + racine.rechercher(6));
        System.out.println("Rechercher 9 : " + racine.rechercher(9));
    }
}
