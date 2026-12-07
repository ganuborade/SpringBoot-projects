package congnify;
import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Temperature Converter ===");
            System.out.println("1. Celsius (°C) to Fahrenheit (°F)");
            System.out.println("2. Fahrenheit (°F) to Celsius (°C)");
            System.out.println("3. Exit");
            System.out.print("Choose conversion direction (1-3): ");

            // Validate menu selection
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter 1, 2, or 3.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            if (choice == 3) {
                System.out.println("Exiting Temperature Converter. Goodbye!");
                break;
            }

            if (choice != 1 && choice != 2) {
                System.out.println("Invalid option! Please choose 1, 2, or 3.");
                continue;
            }

            // Step 1: Accept temperature input
            System.out.print("Enter the temperature value: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid temperature! Please enter a numeric value.");
                scanner.next();
                continue;
            }

            double inputTemp = scanner.nextDouble();
            double convertedTemp;

            // Step 2 & 3: Conversion logic based on chosen direction
            switch (choice) {
                case 1:
                    // Formula: F = (C * 9/5) + 32
                    convertedTemp = (inputTemp * 9.0 / 5.0) + 32.0;
                    System.out.printf("Result: %.2f °C = %.2f °F%n", inputTemp, convertedTemp);
                    break;

                case 2:
                    // Formula: C = (F - 32) * 5/9
                    convertedTemp = (inputTemp - 32.0) * 5.0 / 9.0;
                    System.out.printf("Result: %.2f °F = %.2f °C%n", inputTemp, convertedTemp);
                    break;
            }
        }

        scanner.close();
    }
}
