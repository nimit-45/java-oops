import java.util.InputMismatchException;
import java.util.Scanner;

public class S4Q09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter the numerator: ");
            int numerator = scanner.nextInt();
            System.out.print("Enter the denominator: ");
            int denominator = scanner.nextInt();
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException exception) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (InputMismatchException exception) {
            System.out.println("Error: Please enter numeric whole numbers.");
        } finally {
            System.out.println("Program Execution Completed");
            scanner.close();
        }
    }
}
