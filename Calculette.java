
public class Calculette {

    public static int addition(int a, int b) {
        return a + b;
    }

    public static int soustraction(int a, int b) {
        return a - b ;
    }

    public static void main(String[] args) {
        System.out.println("1 + 3 = " + addition(1,3));
    }

    public static int division(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zero");
        }
        return a / b;
    }
}