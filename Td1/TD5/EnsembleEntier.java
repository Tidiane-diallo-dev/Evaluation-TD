import java.util.ArrayList;

public class EnsembleEntier {
    private ArrayList<Integer> elements; // encapsulation

    // Constructeur
    public EnsembleEntier() {
        elements = new ArrayList<>();
    }

    // Ajouter un élément sans doublon
    public void ajouter(int n) {
        if (!elements.contains(n)) {
            elements.add(n);
        } else {
            System.out.println("⚠️ L’élément " + n + " existe déjà !");
        }
    }

    // Supprimer un élément
    public void supprimer(int n) {
        if (elements.contains(n)) {
            elements.remove(Integer.valueOf(n));
        } else {
            System.out.println("⚠️ L’élément " + n + " n’existe pas !");
        }
    }

    // Vérifier si un élément est présent
    public boolean contient(int n) {
        return elements.contains(n);
    }

    // Union entre deux ensembles
    public EnsembleEntier union(EnsembleEntier e) {
        EnsembleEntier res = new EnsembleEntier();
        res.elements.addAll(this.elements);
        for (int n : e.elements) {
            if (!res.elements.contains(n)) res.elements.add(n);
        }
        return res;
    }

    // Intersection entre deux ensembles
    public EnsembleEntier intersection(EnsembleEntier e) {
        EnsembleEntier res = new EnsembleEntier();
        for (int n : this.elements) {
            if (e.elements.contains(n)) res.elements.add(n);
        }
        return res;
    }

    // Différence entre deux ensembles
    public EnsembleEntier difference(EnsembleEntier e) {
        EnsembleEntier res = new EnsembleEntier();
        for (int n : this.elements) {
            if (!e.elements.contains(n)) res.elements.add(n);
        }
        return res;
    }

    // Affichage de l’ensemble
    public void afficher() {
        System.out.println(elements);
    }

    // Programme principal pour tester
    public static void main(String[] args) {
        EnsembleEntier A = new EnsembleEntier();
        EnsembleEntier B = new EnsembleEntier();

        A.ajouter(1);
        A.ajouter(2);
        A.ajouter(3);

        B.ajouter(3);
        B.ajouter(4);
        B.ajouter(5);

        System.out.print("A = "); A.afficher();
        System.out.print("B = "); B.afficher();

        EnsembleEntier union = A.union(B);
        EnsembleEntier inter = A.intersection(B);
        EnsembleEntier diff = A.difference(B);

        System.out.print("A ∪ B = "); union.afficher();
        System.out.print("A ∩ B = "); inter.afficher();
        System.out.print("A - B = "); diff.afficher();

        // Vérification
        System.out.println("A contient 2 ? " + A.contient(2));
        System.out.println("B contient 2 ? " + B.contient(2));

        // Suppression et gestion d’erreur
        A.supprimer(3);
        A.supprimer(10); // élément inexistant
        System.out.print("A après suppression = "); A.afficher();
    }
}
