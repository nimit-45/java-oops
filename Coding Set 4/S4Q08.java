class BankAccount8 {
    private String accountNumber;
    private double balance;

    public BankAccount8(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void withdraw(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new Exception("Insufficient balance in account " + accountNumber + ".");
        }
        balance -= amount;
        System.out.printf("Withdrawal successful. Remaining balance: %.2f%n", balance);
    }
}

public class S4Q08 {
    public static void main(String[] args) {
        BankAccount8 account = new BankAccount8("AC1001", 5000);
        double[] amounts = {1200, 6000, 0};
        for (double amount : amounts) {
            try {
                System.out.printf("Attempting withdrawal: %.2f%n", amount);
                account.withdraw(amount);
            } catch (Exception exception) {
                System.out.println("Error: " + exception.getMessage());
            } finally {
                System.out.println("Withdrawal attempt completed.");
            }
        }
    }
}
