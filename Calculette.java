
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
        System.out.println("2 ^ 3 = " + puissance(2, 3));
    }

    public static int puissance(int base, int exposant) {
        return (int) Math.pow(base, exposant);
    }
    
    /**
     * Divise deux entiers.
     *
     * @param a le dividende
     * @param b le diviseur
     * @return le quotient a / b
     * @throws ArithmeticException si b est nul
    */
    public static int diviser(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zéro");
        }
        return a / b;
    }
}
