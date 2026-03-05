import java.util.Random;
import java.util.Scanner;
public class GuessTheNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(100) + 1; 
        int guess = 0;
        int attempts = 0;
        System.out.println("Welcome to the Guess the Number Game!");
        System.out.println("I have generated a number between 1 and 100.");
        System.out.println("Try to guess it!");
        while (guess != number) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;
            if (guess > number) {
                System.out.println("Your guess too high! Try again.");
            } else if (guess < number) {
                System.out.println("Your guess too low! Try again.");
            } else {
                System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
            }
        }

        sc.close();
    }
}
