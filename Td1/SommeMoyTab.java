import java.util.Scanner;

public class SommeMoyenneTableau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] tab = new int[n];

        int somme = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Entrez l’élément " + (i + 1) + " : ");
            tab[i] = sc.nextInt();
            somme += tab[i];
        }

        double moyenne = (double) somme / n;
        System.out.println("Somme = " + somme);
        System.out.println("Moyenne = " + moyenne);
        sc.close();
    }
}
