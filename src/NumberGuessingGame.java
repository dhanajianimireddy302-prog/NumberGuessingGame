

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static int totalWins = 0;
    static int totalLosses = 0;

    public static void main(String[] args) {

        System.out.println("------------------------------------");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("-----------------------------------");

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Try to guess the randomly generated number.");

        int round = 1;
        boolean playAgain = true;

        while (playAgain) {

            System.out.println("\n--------- ROUND " + round + " -----------");

            // Select level
            int[] settings = selectDifficulty();

            int maxNumber = settings[0];
            int maxAttempts = settings[1];

            // Generate random number
            int secretNumber = random.nextInt(maxNumber) + 1;

            System.out.println("\nI have generated a number between 1 and "
                    + maxNumber);

            System.out.println("You have " + maxAttempts
                    + " attempts to guess it.");

            int attempts = 0;
            boolean guessedCorrectly = false;

            // Guessing loop
            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                // Validate input
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();

                // Validate range
                if (guess < 1 || guess > maxNumber) {
                    System.out.println("Please enter a number between 1 and "
                            + maxNumber);
                    continue;
                }

                attempts++;

                if (guess > secretNumber) {

                    System.out.println("Too High!");

                } else if (guess < secretNumber) {

                    System.out.println("Too Low!");

                } else {

                    System.out.println("Correct! You Won!");
                    guessedCorrectly = true;
                    totalWins++;
                    break;
                }

                System.out.println("Remaining Attempts: "
                        + (maxAttempts - attempts));
            }

            // Winning or losing result
            if (guessedCorrectly) {

                System.out.println("\nCongratulations!");

            } else {

                System.out.println("\nYou Lost!");
                System.out.println("The correct number was: "
                        + secretNumber);

                totalLosses++;
            }

            // Round summary
            System.out.println("\n========== ROUND SUMMARY ==========");
            System.out.println("Round: " + round);
            System.out.println("Attempts Used: " + attempts);
            System.out.println("Result: "
                    + (guessedCorrectly ? "WIN" : "LOSS"));

            // Play again option
            System.out.print("\nDo you want to play again? (Yes/No): ");

            String choice = sc.next();

            if (choice.equalsIgnoreCase("yes")
                    || choice.equalsIgnoreCase("y")) {

                playAgain = true;
                round++;

            } else if (choice.equalsIgnoreCase("no")
                    || choice.equalsIgnoreCase("n")) {

                playAgain = false;

            } else {

                System.out.println("Invalid choice. Exiting the game.");
                playAgain = false;
            }
        }

        // Final score
        System.out.println("\n------------------------------");
        System.out.println("          FINAL SCORE");
        System.out.println("-----------------------------------");
        System.out.println("Total Rounds: " + (round));
        System.out.println("Total Wins: " + totalWins);
        System.out.println("Total Losses: " + totalLosses);

        System.out.println("\nThanks for playing!");
        System.out.println("------------------------------");

        sc.close();
    }

    // Method to select level
    public static int[] selectDifficulty() {

        int maxNumber = 100;
        int maxAttempts = 7;

        while (true) {

            System.out.println("\nSelect Difficulty:");
            System.out.println("1. Easy");
            System.out.println("2. Medium");
            System.out.println("3. Hard");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice! Enter 1, 2, or 3.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    maxNumber = 50;
                    maxAttempts = 10;
                    break;

                case 2:
                    maxNumber = 100;
                    maxAttempts = 7;
                    break;

                case 3:
                    maxNumber = 200;
                    maxAttempts = 5;
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
                    continue;
            }

            break;
        }

        return new int[]{maxNumber, maxAttempts};
    }
}
