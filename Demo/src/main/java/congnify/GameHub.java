package congnify;
import java.util.Random;
import java.util.Scanner;

public class GameHub {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to the Cognifyz Java Game Hub ===");
        System.out.println("1. Number Guessing Game");
        System.out.println("2. Java Basics Quiz Game");
        System.out.print("Choose a game (Enter 1 or 2): ");

        // Main menu conditional check
        if (scanner.hasNextInt()) {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear leftover newline character

            if (choice == 1) {
                playGuessingGame(scanner);
            } else if (choice == 2) {
                playQuizGame(scanner);
            } else {
                System.out.println("Invalid choice! Please restart and select 1 or 2.");
            }
        } else {
            System.out.println("Invalid input! Please enter a number (1 or 2).");
        }

        scanner.close();
    }

    // Method 1: Number Guessing Game
    public static void playGuessingGame(Scanner scanner) {
        Random random = new Random();
        int secretNumber = random.nextInt(20) + 1;
        int maxAttempts = 5;
        int attemptsUsed = 0;
        boolean hasWon = false;

        System.out.println("\n--- Number Guessing Game ---");
        System.out.println("Guess the secret number between 1 and 20. You have " + maxAttempts + " attempts.");

        while (attemptsUsed < maxAttempts) {
            System.out.print("\nAttempt " + (attemptsUsed + 1) + "/" + maxAttempts + " - Enter your guess: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a whole number.");
                scanner.next();
                continue;
            }

            int guess = scanner.nextInt();

            if (guess < 1 || guess > 20) {
                System.out.println("Out of bounds! Enter a number between 1 and 20.");
                continue;
            }

            attemptsUsed++;

            if (guess == secretNumber) {
                System.out.println("Congratulations! You guessed " + secretNumber + " in " + attemptsUsed + " attempts.");
                hasWon = true;
                break;
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try a higher number.");
            } else {
                System.out.println("Too high! Try a lower number.");
            }
        }

        if (!hasWon) {
            System.out.println("\nGame Over! You used all attempts. The number was " + secretNumber + ".");
        }
    }

    // Method 2: Text-Based Quiz Game
    public static void playQuizGame(Scanner scanner) {
        int score = 0;
        int totalQuestions = 4;

        System.out.println("\n--- Java Basics Quiz Game ---");
        System.out.println("Type A, B, C, or D and press Enter.\n");

        // Question 1
        System.out.println("1. Which keyword is used to create a class in Java?");
        System.out.println("A) struct   B) class   C) define   D) object");
        System.out.print("Your answer: ");
        if (scanner.nextLine().trim().toUpperCase().equals("B")) {
            System.out.println("Correct!\n");
            score++;
        } else {
            System.out.println("Wrong! Correct answer: B) class.\n");
        }

        // Question 2
        System.out.println("2. Which data type stores true or false values?");
        System.out.println("A) int   B) String   C) boolean   D) char");
        System.out.print("Your answer: ");
        if (scanner.nextLine().trim().toUpperCase().equals("C")) {
            System.out.println("Correct!\n");
            score++;
        } else {
            System.out.println("Wrong! Correct answer: C) boolean.\n");
        }

        // Question 3
        System.out.println("3. Which method is the entry point of a Java program?");
        System.out.println("A) start()   B) run()   C) init()   D) main()");
        System.out.print("Your answer: ");
        if (scanner.nextLine().trim().toUpperCase().equals("D")) {
            System.out.println("Correct!\n");
            score++;
        } else {
            System.out.println("Wrong! Correct answer: D) main().\n");
        }

        // Question 4
        System.out.println("4. Which symbol ends a statement in Java?");
        System.out.println("A) ;   B) :   C) .   D) ,");
        System.out.print("Your answer: ");
        if (scanner.nextLine().trim().toUpperCase().equals("A")) {
            System.out.println("Correct!\n");
            score++;
        } else {
            System.out.println("Wrong! Correct answer: A) ;\n");
        }

        // Final Score Evaluation
        System.out.println("=== Quiz Completed! ===");
        System.out.println("Final Score: " + score + "/" + totalQuestions);

        if (score == totalQuestions) {
            System.out.println("Result: Excellent! Perfect score.");
        } else if (score >= 2) {
            System.out.println("Result: Good job! You passed.");
        } else {
            System.out.println("Result: Keep practicing and try again.");
        }
    }
}
