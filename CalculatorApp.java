import java.util.Scanner;

/**
 * CalculatorApp.java
 * Java Internship Task 2
 * Demonstrates variables, data types, Scanner input,
 * arithmetic operations, type casting, and variable scope.
 */

public class CalculatorApp {

    // Static variable (shared across class)
    static final String APP_NAME = "Console Calculator";

    // Instance variable
    int operationCount = 0;

    public static void main(String[] args) {

        // Create object to access instance variable
        CalculatorApp app = new CalculatorApp();

        // Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Primitive data types
        byte b = 10;          // 1 byte
        short s = 100;        // 2 bytes
        int i = 1000;         // 4 bytes
        long l = 10000L;      // 8 bytes
        float f = 10.5f;      // 4 bytes
        double d = 20.75;     // 8 bytes
        char c = 'A';         // 2 bytes
        boolean flag = true;  // 1 bit

        System.out.println("=== " + APP_NAME + " ===");

        // Local variables
        double num1, num2;
        char operator;

        System.out.print("Enter first number: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }
        num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }
        num2 = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        operator = scanner.next().charAt(0);

        double result;
        boolean validOperation = true;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                    return;
                }
                result = num1 / num2;
                break;

            default:
                System.out.println("Invalid operator.");
                validOperation = false;
                result = 0;
        }

        if (validOperation) {
            app.operationCount++;

            // Type casting example
            int intResult = (int) result; // Explicit casting

            // Formatted output
            System.out.printf("Result: %.2f%n", result);
            System.out.println("Result after type casting to int: " + intResult);
            System.out.println("Operations performed: " + app.operationCount);
        }

        scanner.close();
    }
}
