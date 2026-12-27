import java.util.Scanner;

public class ArithmeticOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float a, b;

        // Input two numbers
        System.out.print("Enter two numbers: ");
        a = sc.nextFloat();
        b = sc.nextFloat();

        // Perform arithmetic operations
        System.out.printf("Addition = %.2f%n", (a + b));
        System.out.printf("Subtraction = %.2f%n", (a - b));
        System.out.printf("Multiplication = %.2f%n", (a * b));

        // Check division by zero
        if (b != 0)
            System.out.printf("Division = %.2f%n", (a / b));
        else
            System.out.println("Division is not possible.");

        sc.close();
    }
}