import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        double num1, num2, result;
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter numbers
        System.out.println("Enter the first number:");
        num1 = scanner.nextDouble();

        System.out.println("Enter the second number:");
        num2 = scanner.nextDouble();

        // Prompt the user to choose an operator
        System.out.println("Enter the operator (+, -, *, /):");
        char operator = scanner.next().charAt(0);

        // Perform calculation based on the operator using a switch statement
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println(num1 + " + " + num2 + " = " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println(num1 + " - " + num2 + " = " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println(num1 + " * " + num2 + " = " + result);
                break;

            case '/':
                // Handle division by zero
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println(num1 + " / " + num2 + " = " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Error: Invalid operator entered. Please use +, -, *, or /.");
                break;
        }

        scanner.close();
    }
}
