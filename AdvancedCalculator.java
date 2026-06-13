import java.util.Scanner;

public class AdvancedCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== ADVANCED CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Power");
            System.out.println("6. Square Root");
            System.out.println("7. Percentage");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    add(sc);
                    break;

                case 2:
                    subtract(sc);
                    break;

                case 3:
                    multiply(sc);
                    break;

                case 4:
                    divide(sc);
                    break;

                case 5:
                    power(sc);
                    break;

                case 6:
                    squareRoot(sc);
                    break;

                case 7:
                    percentage(sc);
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
        public static void add(Scanner sc) {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("Result = " + (a + b));
    }

    public static void subtract(Scanner sc) {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("Result = " + (a - b));
    }

    public static void multiply(Scanner sc) {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("Result = " + (a * b));
    }

    public static void divide(Scanner sc) {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        if (b != 0)
            System.out.println("Result = " + (a / b));
        else
            System.out.println("Cannot divide by zero!");
    }

    public static void power(Scanner sc) {
        System.out.print("Enter base: ");
        double a = sc.nextDouble();
        System.out.print("Enter exponent: ");
        double b = sc.nextDouble();

        System.out.println("Result = " + Math.pow(a, b));
    }

    public static void squareRoot(Scanner sc) {
        System.out.print("Enter a number: ");
        double a = sc.nextDouble();

        System.out.println("Result = " + Math.sqrt(a));
    }

    public static void percentage(Scanner sc) {
        System.out.print("Enter obtained marks: ");
        double marks = sc.nextDouble();

        System.out.print("Enter total marks: ");
        double total = sc.nextDouble();

        System.out.println("Percentage = " + ((marks / total) * 100) + "%");
    }
}