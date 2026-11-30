
public class Calculette {

    public static int addition(int a, int b) {
        return a + b;
    }

    public static int soustraction(int a, int b) {
        return a - b ;
    }

    /**
     * Multiplie deux entiers.
     * @param a premier facteur
     * @param b second facteur
     * @return le produit a * b
    */
    public static int multiplication(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        System.out.println("1 + 3 = " + addition(1,3));
    }
}