import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Gib die Anzahl der Monate ein: ");
        int n = scanner.nextInt();

        int ergebnis = Fibonacci.fibonacci(n);

        System.out.println("Nach " + n + " Monaten gibt es "
                + ergebnis + " erwachsene Kaninchenpaare.");

        scanner.close();
    }
}