
class Calculator {
    void calculate(int a, int b) {
        System.out.println("int + int = " + (a + b));
    }

    void calculate(double a, double b) {
        System.out.println("double + double = " + (a + b));
    }

    void calculate(long a, long b) {
        System.out.println("long + long = " + (a + b));
    }

    void calculate(int a, double b) {
        System.out.println("int + double = " + (a + b));
    }
}

public class S3Q02 {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        int i = 10;
        long l = 20L;
        float f = 20.5f;
        double d = 4.25;

        c.calculate(i, i);
        c.calculate(i, f);
        c.calculate(l, l);
        c.calculate(d, d);

        c.calculate(10, 20.5f);
        c.calculate(10, 20);

        c.calculate(10L, 20L);
        c.calculate(10, (double) 20L);

        System.out.println("calculate(10, 20L) is ambiguous");
    }
}
