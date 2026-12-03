class Payment {
    protected String accountName;

    Payment(String accountName) {
        this.accountName = accountName;
    }

    void processPayment(double amount) {
        processPayment(amount, "NO-REFERENCE");
    }

    void processPayment(double amount, String reference) {
        if (amount <= 0) {
            System.out.println("Rejected: amount must be positive.");
            return;
        }
        System.out
                .println("Payment processed for " + accountName + ", amount: " + amount + ", reference: " + reference);
    }
}

class CreditCardPayment extends Payment {
    CreditCardPayment(String accountName) {
        super(accountName);
    }

    @Override
    void processPayment(double amount, String reference) {
        if (amount <= 0) {
            System.out.println("Card payment rejected: invalid amount.");
            return;
        }
        System.out.println("Credit card authorized.");
        super.processPayment(amount, reference);
    }
}

class UPIPayment extends Payment {
    UPIPayment(String accountName) {
        super(accountName);
    }

    @Override
    void processPayment(double amount, String reference) {
        if (amount <= 0) {
            System.out.println("UPI payment rejected: invalid amount.");
            return;
        }
        System.out.println("UPI transfer initiated.");
        super.processPayment(amount, reference);
    }
}

class NetBankingPayment extends Payment {
    NetBankingPayment(String accountName) {
        super(accountName);
    }

    @Override
    void processPayment(double amount, String reference) {
        if (amount <= 0) {
            System.out.println("Net banking payment rejected: invalid amount.");
            return;
        }
        System.out.println("Bank login verified.");
        super.processPayment(amount, reference);
    }
}

public class S3Q10 {
    public static void main(String[] args) {
        Payment[] payments = { new CreditCardPayment("Asha"), new UPIPayment("Ravi"), new NetBankingPayment("Mina") };
        double[] amounts = { 1250, 800, -50 };
        for (int i = 0; i < payments.length; i++) {
            payments[i].processPayment(amounts[i], "TXN-10" + (i + 1));
        }
        payments[0].processPayment(500);
    }
}
