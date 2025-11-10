import java.util.Scanner;

public class MaxTroisNombres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le premier nombre : ");
        int a = sc.nextInt();
        System.out.print("Entrez le deuxième nombre : ");
        int b = sc.nextInt();
        System.out.print("Entrez le troisième nombre : ");
        int c = sc.nextInt();

        int max;
        if (a >= b && a >= c)
            max = a;
        else if (b >= a && b >= c)
            max = b;
        else
            max = c;

        System.out.println("Le plus grand nombre est : " + max);
        sc.close();
    }
}
