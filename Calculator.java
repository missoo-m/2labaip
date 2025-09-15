public class Calculator {
    public static double add(double a, double b) {
        return a + b;
    }
    public static double subtract(double a, double b) {
        return a - b;
    }
    public static double multiply(double a, double b) {
        return a * b;
    }
    public static double divide(double a, double b) {
        if (b != 0) {
            return a / b;
        } else {
            return 0; // или сообщение об ошибке
        }
    }
    public static void main(String[] args) {
    }
}