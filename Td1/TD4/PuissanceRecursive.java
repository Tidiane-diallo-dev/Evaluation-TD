public class PuissanceRecursive {

    public static int puissance(int a, int n) {
        if (n == 0) return 1;          // cas de base
        else return a * puissance(a, n - 1); // appel récursif
    }

    public static void main(String[] args) {
        int a = 2, n = 5;
        System.out.println(a + "^" + n + " = " + puissance(a, n));
    }
}
