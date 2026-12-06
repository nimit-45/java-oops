interface Payment2 {
    void makePayment(double amount);

    void generateReceipt();
}

class CreditCardPayment2 implements Payment2 {
    private double amount;

    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("Credit card charged: %.2f%n", amount);
    }

    public void generateReceipt() {
        System.out.printf("Credit card receipt for %.2f%n", amount);
    }
}

class UPIPayment2 implements Payment2 {
    private double amount;

    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("UPI payment sent: %.2f%n", amount);
    }

    public void generateReceipt() {
        System.out.printf("UPI receipt for %.2f%n", amount);
    }
}

class CashPayment2 implements Payment2 {
    private double amount;

    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("Cash received: %.2f%n", amount);
    }

    public void generateReceipt() {
        System.out.printf("Cash receipt for %.2f%n", amount);
    }
}

public class S4Q02 {
    public static void main(String[] args) {
        Payment2 payment;
        payment = new CreditCardPayment2();
        payment.makePayment(1250.50);
        payment.generateReceipt();
        payment = new UPIPayment2();
        payment.makePayment(725.00);
        payment.generateReceipt();
        payment = new CashPayment2();
        payment.makePayment(300.00);
        payment.generateReceipt();
    }
}
