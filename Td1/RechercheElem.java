import java.util.Scanner;

public class RechercheElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Taille du tableau : ");
        int n = sc.nextInt();
        int[] tab = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Élément " + (i + 1) + " : ");
            tab[i] = sc.nextInt();
        }

        System.out.print("Valeur à rechercher : ");
        int x = sc.nextInt();

        boolean trouve = false;
        for (int i = 0; i < n; i++) {
            if (tab[i] == x) {
                trouve = true;
                break;
            }
        }

        if (trouve)
            System.out.println("L’élément " + x + " est présent.");
        else
            System.out.println("L’élément " + x + " n’est pas présent.");

        sc.close();
    }
}
