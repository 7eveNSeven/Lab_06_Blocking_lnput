import java.util.Scanner;
import java.util.Random;

public class HighorLow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        // Generate random number between 1 and 10
        int randomNumber = rand.nextInt(10) + 1;

        int guess;
        // Bulletproof input with do-while
        do {
            System.out.print("Enter your guess (1-10): ");
            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number between 1 and 10: ");
                input.next(); // clear invalid input
            }
            guess = input.nextInt();
        } while (guess < 1 || guess > 10);

        // Display random number
        System.out.println("The random number was: " + randomNumber);

        // Compare guess
        if (guess < randomNumber) {
            System.out.println("Your guess was too low!");
        } else if (guess > randomNumber) {
            System.out.println("Your guess was too high!");
        } else {
            System.out.println("On the money!");
        }

        input.close();
    }
}
