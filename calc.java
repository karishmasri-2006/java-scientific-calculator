import java.util.Scanner;

public class calc {

    // Method to calculate factorial
    public static long factorial(int n) {
        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    public static void main(String[] args) {

        // Scanner object for user input
        Scanner sc = new Scanner(System.in);

        int choice;

        // Loop runs until the user selects Exit
        do {

            // Display calculator menu
            System.out.println("\n===== Scientific Calculator =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Power");
            System.out.println("6. Square Root");
            System.out.println("7. Sin");
            System.out.println("8. Cos");
            System.out.println("9. Tan");
            System.out.println("10. Factorial");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            try {

                double a, b;

                switch (choice) {

                    // Addition
                    case 1:
                        System.out.print("Enter first number: ");
                        a = sc.nextDouble();

                        System.out.print("Enter second number: ");
                        b = sc.nextDouble();

                        System.out.println("Result = " + (a + b));
                        break;

                    // Subtraction
                    case 2:
                        System.out.print("Enter first number: ");
                        a = sc.nextDouble();

                        System.out.print("Enter second number: ");
                        b = sc.nextDouble();

                        System.out.println("Result = " + (a - b));
                        break;

                    // Multiplication
                    case 3:
                        System.out.print("Enter first number: ");
                        a = sc.nextDouble();

                        System.out.print("Enter second number: ");
                        b = sc.nextDouble();

                        System.out.println("Result = " + (a * b));
                        break;

                    // Division
                    case 4:
                        System.out.print("Enter first number: ");
                        a = sc.nextDouble();

                        System.out.print("Enter second number: ");
                        b = sc.nextDouble();

                        if (b == 0) {
                            System.out.println("Error: Cannot divide by zero!");
                        } else {
                            System.out.println("Result = " + (a / b));
                        }
                        break;

                    // Power
                    case 5:
                        System.out.print("Enter base: ");
                        a = sc.nextDouble();

                        System.out.print("Enter exponent: ");
                        b = sc.nextDouble();

                        System.out.println("Result = " + Math.pow(a, b));
                        break;

                    // Square Root
                    case 6:
                        System.out.print("Enter number: ");
                        a = sc.nextDouble();

                        if (a < 0) {
                            System.out.println("Error: Square root of a negative number is not allowed.");
                        } else {
                            System.out.println("Result = " + Math.sqrt(a));
                        }
                        break;

                    // Sine Function
                    case 7:
                        System.out.print("Enter angle in degrees: ");
                        a = sc.nextDouble();

                        System.out.println("Result = "
                                + Math.sin(Math.toRadians(a)));
                        break;

                    // Cosine Function
                    case 8:
                        System.out.print("Enter angle in degrees: ");
                        a = sc.nextDouble();

                        System.out.println("Result = "
                                + Math.cos(Math.toRadians(a)));
                        break;

                    // Tangent Function
                    case 9:
                        System.out.print("Enter angle in degrees: ");
                        a = sc.nextDouble();

                        System.out.println("Result = "
                                + Math.tan(Math.toRadians(a)));
                        break;

                    // Factorial
                    case 10:
                        System.out.print("Enter a number: ");
                        int n = sc.nextInt();

                        if (n < 0) {
                            System.out.println("Error: Factorial is not defined for negative numbers.");
                        } else if (n > 20) {
                            System.out.println("Error: Number too large. Please enter a value between 0 and 20.");
                        } else {
                            System.out.println("Factorial = " + factorial(n));
                        }
                        break;

                    // Exit Program
                    case 11:
                        System.out.println("Exiting Calculator...");
                        break;

                    // Invalid Menu Choice
                    default:
                        System.out.println("Invalid Choice! Please select a valid option.");

                }

            } catch (Exception e) {

                // Handles invalid input such as letters instead of numbers
                System.out.println("Invalid Input! Please enter numeric values only.");
                sc.nextLine();

            }

        } while (choice != 11);

        // Close scanner to free resources
        sc.close();
    }
}