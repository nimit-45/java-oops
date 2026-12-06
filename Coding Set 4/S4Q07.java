import java.util.ArrayList;

public class S4Q07 {
    public static void main(String[] args) {
        int number = 42;
        Integer wrappedNumber = number;
        int unboxedNumber = wrappedNumber;
        System.out.println("Original int: " + number);
        System.out.println("Integer after autoboxing: " + wrappedNumber);
        System.out.println("int after unboxing: " + unboxedNumber);

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int sum = 0;
        for (int value : numbers) {
            sum += value;
        }
        double average = (double) sum / numbers.size();
        System.out.println("Numbers: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        int parsedInteger = Integer.parseInt("123");
        double parsedDouble = Double.parseDouble("45.6");
        String numberText = Integer.toString(parsedInteger);
        System.out.println("Integer.parseInt: " + parsedInteger);
        System.out.println("Double.parseDouble: " + parsedDouble);
        System.out.println("Integer.toString: " + numberText);
    }
}
