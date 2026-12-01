public class S2Q02 {
    static class BankAccount {
        private int accountNumber;
        private String accountHolder;
        private double balance;

        BankAccount(int accountNumber, String accountHolder) {
            this(accountNumber, accountHolder, 0);
        }

        BankAccount(int accountNumber, String accountHolder, double openingBalance) {
            this.accountNumber = accountNumber;
            this.accountHolder = accountHolder;
            if (openingBalance >= 0)
                balance = openingBalance;
        }

        public void deposit(double amount) {
            if (amount > 0)
                balance += amount;
            else
                System.out.println("Deposit amount must be positive.");
        }

        public void withdraw(double amount) {
            if (amount <= 0)
                System.out.println("Withdrawal amount must be positive.");
            else if (amount > balance)
                System.out.println("Insufficient balance.");
            else
                balance -= amount;
        }

        public void displayBalance() {
            System.out.println("Account: " + accountNumber + ", Holder: " + accountHolder
                    + ", Balance: " + balance);
        }
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, "Rohit");
        BankAccount a2 = new BankAccount(1002, "Vasu", 5000);
        a1.deposit(2000);
        a2.withdraw(1500);
        a1.displayBalance();
        a2.displayBalance();
    }
}
