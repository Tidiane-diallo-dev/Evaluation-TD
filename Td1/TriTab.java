import java.util.Scanner;

public class TriTableau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Taille du tableau : ");
        int n = sc.nextInt();
        int[] tab = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Élément " + (i + 1) + " : ");
            tab[i] = sc.nextInt();
        }

        // Tri à bulles
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (tab[j] > tab[j + 1]) {
                    int temp = tab[j];
                    tab[j] = tab[j + 1];
                    tab[j + 1] = temp;
                }
            }
        }

        System.out.print("Tableau trié : ");
        for (int i = 0; i < n; i++)
            System.out.print(tab[i] + " ");
        sc.close();
    }
}
