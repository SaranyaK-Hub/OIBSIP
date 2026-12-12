package numberguessing;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int round = 0;
        String playAgain = "yes";

        while (playAgain.equalsIgnoreCase("yes")) {

            round++;

            System.out.println("\n===== NUMBER GUESSING GAME =====");
            System.out.println("1. Easy");
            System.out.println("2. Medium");
            System.out.println("3. Hard");

            System.out.print("Choose difficulty: ");
            int choice = sc.nextInt();

            int maxNumber = 100;
            int maxAttempts = 7;

            if (choice == 1) {
                maxNumber = 50;
                maxAttempts = 10;
            }
            else if (choice == 2) {
                maxNumber = 100;
                maxAttempts = 7;
            }
            else if (choice == 3) {
                maxNumber = 200;
                maxAttempts = 5;
            }
            else {
                System.out.println("Invalid choice!");
                round--;
                continue;
            }

            int number = random.nextInt(maxNumber) + 1;
            int guess;
            int attempts = 0;
            boolean correct = false;

            System.out.println("\nGuess a number between 1 and " + maxNumber);
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                guess = sc.nextInt();

                attempts++;

                if (guess > number) {
                    System.out.println("Too High!");
                }
                else if (guess < number) {
                    System.out.println("Too Low!");
                }
                else {
                    System.out.println("Correct!");
                    correct = true;
                    break;
                }

                System.out.println("Attempts: " + attempts + "/" + maxAttempts);
            }

            if (correct) {
                System.out.println("\nYou guessed it in " + attempts + " attempts!");
            }
            else {
                System.out.println("\nYou Lost!");
                System.out.println("Correct number was: " + number);
            }

            System.out.println("\n===== ROUND " + round + " SUMMARY =====");

            if (correct) {
                System.out.println("Round " + round + " - guessed in " + attempts + " attempts");
            }
            else {
                System.out.println("Round " + round + " - Failed after " + attempts + " attempts");
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();
        }

        System.out.println("\nThank you for playing!");

        sc.close();
    }
}
