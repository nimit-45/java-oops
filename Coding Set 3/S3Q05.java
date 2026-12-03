class Account {
    protected String accountNumber;
    protected double balance;

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        deposit(amount, "Deposit");
    }

    void deposit(double amount, String description) {
        if (amount > 0) {
            balance += amount;
            System.out.println(description + " added: " + amount);
        } else
            System.out.println("Deposit amount must be positive.");
    }

    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance)
            return false;
        balance -= amount;
        return true;
    }

    double calculateInterest() {
        return 0;
    }

    void showBalance() {
        System.out.println(accountNumber + " balance: " + balance);
    }
}

class SavingsAccount extends Account {
    SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    boolean withdraw(double amount) {
        if (amount <= 0 || balance - amount < 500)
            return false;
        balance -= amount;
        return true;
    }

    @Override
    double calculateInterest() {
        return balance * 0.04;
    }
}

class CurrentAccount extends Account {
    CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance + 1000)
            return false;
        balance -= amount;
        return true;
    }
}

public class S3Q05 {
    public static void main(String[] args) {
        Account[] accounts = { new SavingsAccount("S-101", 5000), new CurrentAccount("C-201", 3000) };
        for (Account account : accounts) {
            account.deposit(500, "Salary credit");
            System.out.println("Withdrawal accepted: " + account.withdraw(4000));
            account.showBalance();
            System.out.println("Interest: " + account.calculateInterest());
        }
    }
}
