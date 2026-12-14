class S5BankAccount {
    private int balance = 10000;

    synchronized void withdraw(int amount) {
        String name = Thread.currentThread().getName();
        if (balance >= amount) {
            System.out.println(name + " is withdrawing " + amount);
            balance -= amount;
            System.out.println(name + " completed the withdrawal");
        } else {
            System.out.println(name + " could not withdraw " + amount + " because the balance is insufficient");
        }
    }

    synchronized int getBalance() {
        return balance;
    }
}

class S5WithdrawalTask extends Thread {
    private S5BankAccount account;

    S5WithdrawalTask(S5BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    public void run() {
        account.withdraw(7000);
    }
}

public class S5Q08 {
    public static void main(String[] args) throws InterruptedException {
        S5BankAccount account = new S5BankAccount();
        Thread first = new S5WithdrawalTask(account, "Thread 1");
        Thread second = new S5WithdrawalTask(account, "Thread 2");
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Remaining balance: " + account.getBalance());
    }
}