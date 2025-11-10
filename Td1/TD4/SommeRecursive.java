public class SommeRecursive {

    public static int sommeTableau(int[] T, int n) {
        if (n == 0) return 0;                // cas de base
        else return T[n - 1] + sommeTableau(T, n - 1); // récursivité
    }

    public static void main(String[] args) {
        int[] tab = {2, 4, 6, 8};
        System.out.println("Somme du tableau = " + sommeTableau(tab, tab.length));
    }
}
