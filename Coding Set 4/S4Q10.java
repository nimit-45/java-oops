import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Student10 {
    private String name;
    private int age;

    public Student10(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void checkEligibility() throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException(name + " must be at least 18 years old.");
        }
        System.out.println("Student is Eligible");
    }
}

public class S4Q10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            System.out.print("Enter student age: ");
            int age = scanner.nextInt();
            Student10 student = new Student10(name, age);
            student.checkEligibility();
        } catch (InvalidAgeException exception) {
            System.out.println("Ineligible: " + exception.getMessage());
        } catch (InputMismatchException exception) {
            System.out.println("Error: Please enter age as a whole number.");
        } finally {
            scanner.close();
        }
    }
}
