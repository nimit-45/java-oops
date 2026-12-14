class S5Calculator<T extends Number> {
    private T first;
    private T second;

    S5Calculator(T first, T second) {
        this.first = first;
        this.second = second;
    }

    void displayResults() {
        double a = first.doubleValue();
        double b = second.doubleValue();
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        if (b == 0) {
            System.out.println("Division: Cannot divide by zero");
        } else {
            System.out.println("Division: " + (a / b));
        }
    }
}

public class S5Q01 {
    public static void main(String[] args) {
        System.out.println("Integer calculator:");
        new S5Calculator<Integer>(20, 5).displayResults();
        System.out.println("Double calculator:");
        new S5Calculator<Double>(7.5, 0.0).displayResults();
    }
}