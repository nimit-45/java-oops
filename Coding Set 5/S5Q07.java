class S5EvenTask implements Runnable {
    public void run() {
        for (int number = 2; number <= 20; number += 2) {
            System.out.println(Thread.currentThread().getName() + ": " + number);
        }
    }
}

class S5OddTask implements Runnable {
    public void run() {
        for (int number = 1; number <= 19; number += 2) {
            System.out.println(Thread.currentThread().getName() + ": " + number);
        }
    }
}

public class S5Q07 {
    public static void main(String[] args) {
        Thread evenThread = new Thread(new S5EvenTask(), "Even thread");
        Thread oddThread = new Thread(new S5OddTask(), "Odd thread");
        evenThread.start();
        oddThread.start();
    }
}