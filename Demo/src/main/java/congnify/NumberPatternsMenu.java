package congnify;
import java.util.Scanner;

public class NumberPatternsMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n=== Number Pattern Generator Menu ===");
            System.out.println("1. Solid Number Pyramid");
            System.out.println("2. Right-Angled Number Triangle");
            System.out.println("3. Inverted Number Triangle");
            System.out.println("4. Centered Number Pyramid");
            System.out.println("5. Floyd's Triangle");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            // Validate menu choice
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number between 1 and 6.");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();

            if (choice == 6) {
                System.out.println("Exiting program. Goodbye!");
                break;
            }

            if (choice < 1 || choice > 6) {
                System.out.println("Invalid choice! Please select an option from 1 to 6.");
                continue;
            }

            // Ask for number of rows
            System.out.print("Enter the number of rows (e.g., 5): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Rows must be a positive whole number.");
                scanner.next();
                continue;
            }

            int rows = scanner.nextInt();
            if (rows <= 0) {
                System.out.println("Please enter a number greater than 0.");
                continue;
            }

            System.out.println();

            // Execute the selected pattern using switch-case
            switch (choice) {
                case 1:
                    printSolidPyramid(rows);
                    break;
                case 2:
                    printRightTriangle(rows);
                    break;
                case 3:
                    printInvertedTriangle(rows);
                    break;
                case 4:
                    printCenteredPyramid(rows);
                    break;
                case 5:
                    printFloydsTriangle(rows);
                    break;
            }
        }

        scanner.close();
    }

    // 1. Solid Number Pyramid
    public static void printSolidPyramid(int rows) {
        System.out.println("--- Solid Number Pyramid ---");
        for (int i = 1; i <= rows; i++) {
            for (int space = 1; space <= rows - i; space++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // 2. Right-Angled Number Triangle
    public static void printRightTriangle(int rows) {
        System.out.println("--- Right-Angled Number Triangle ---");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // 3. Inverted Number Triangle
    public static void printInvertedTriangle(int rows) {
        System.out.println("--- Inverted Number Triangle ---");
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // 4. Centered Number Pyramid
    public static void printCenteredPyramid(int rows) {
        System.out.println("--- Centered Number Pyramid ---");
        for (int i = 1; i <= rows; i++) {
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // 5. Floyd's Triangle
    public static void printFloydsTriangle(int rows) {
        System.out.println("--- Floyd's Triangle ---");
        int counter = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
    }
}
