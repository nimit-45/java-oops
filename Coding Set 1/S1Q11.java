import java.util.Scanner;

public class S1Q11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int secretNumber = (int) (Math.random() * 100) + 1;
        int guess;
        int attempts = 0;

        System.out.println("Welcome to Guess the Secret Number!");
        System.out.println("Guess a number between 1 and 100.");

        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess > secretNumber) {
                System.out.println("Too High! Try Again.");
            } 
            else if (guess < secretNumber) {
                System.out.println("Too Low! Try Again.");
            } 
            else {
                System.out.println("Correct! You guessed the number.");
                System.out.println("Total attempts: " + attempts);
            }

        } while (guess != secretNumber);

        sc.close();
    }
}
