
public class FibonacciTest {

    public static void main(String[] args) {

        if (Fibonacci.fibonacci(0) == 0) {
            System.out.println("Test Monat 0 bestanden");
        } else {
            System.out.println("Test Monat 0 fehlgeschlagen");
        }

        if (Fibonacci.fibonacci(1) == 1) {
            System.out.println("Test Monat 1 bestanden");
        } else {
            System.out.println("Test Monat 1 fehlgeschlagen");
        }

        if (Fibonacci.fibonacci(2) == 1) {
            System.out.println("Test Monat 2 bestanden");
        } else {
            System.out.println("Test Monat 2 fehlgeschlagen");
        }

        if (Fibonacci.fibonacci(3) == 2) {
            System.out.println("Test Monat 3 bestanden");
        } else {
            System.out.println("Test Monat 3 fehlgeschlagen");
        }

        if (Fibonacci.fibonacci(4) == 3) {
            System.out.println("Test Monat 4 bestanden");
        } else {
            System.out.println("Test Monat 4 fehlgeschlagen");
        }

        if (Fibonacci.fibonacci(5) == 5) {
            System.out.println("Test Monat 5 bestanden");
        } else {
            System.out.println("Test Monat 5 fehlgeschlagen");
        }

        if (Fibonacci.fibonacci(8) == 21) {
            System.out.println("Test Monat 8 bestanden");
        } else {
            System.out.println("Test Monat 8 fehlgeschlagen");
        }
    }
}
