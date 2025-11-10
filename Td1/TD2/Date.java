public class Date {
    private int jour;
    private int mois;
    private int annee;

    // Constructeur
    public Date(int jour, int mois, int annee) {
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    // Méthode d'affichage
    public void afficher() {
        System.out.println(jour + "/" + mois + "/" + annee);
    }

    // Vérifie si l'année est bissextile
    public boolean bissextile() {
        return (annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0);
    }

    // Méthode pour obtenir le nombre de jours du mois
    private int joursDansMois() {
        switch (mois) {
            case 2: return bissextile() ? 29 : 28;
            case 4: case 6: case 9: case 11: return 30;
            default: return 31;
        }
    }

    // Calcul du jour suivant
    public void dateSuivante() {
        jour++;
        if (jour > joursDansMois()) {
            jour = 1;
            mois++;
            if (mois > 12) {
                mois = 1;
                annee++;
            }
        }
    }

    // Programme de test
    public static void main(String[] args) {
        Date d = new Date(28, 2, 2024);
        System.out.print("Date actuelle : ");
        d.afficher();
        d.dateSuivante();
        System.out.print("Jour suivant : ");
        d.afficher();
    }
}
