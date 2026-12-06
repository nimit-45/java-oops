interface Printable4 {
    void print();
}

interface Scannable4 {
    void scan();
}

class MultiFunctionPrinter4 implements Printable4, Scannable4 {
    public void print() {
        System.out.println("Multifunction printer is printing.");
    }

    public void scan() {
        System.out.println("Multifunction printer is scanning.");
    }
}

class BasicPrinter4 implements Printable4 {
    public void print() {
        System.out.println("Basic printer is printing.");
    }
}

public class S4Q04 {
    public static void main(String[] args) {
        MultiFunctionPrinter4 multi = new MultiFunctionPrinter4();
        multi.print();
        multi.scan();
        BasicPrinter4 basic = new BasicPrinter4();
        basic.print();
        System.out.println("The multifunction printer implements two interfaces.");
    }
}
