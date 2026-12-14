class S5NumberPrinter extends Thread {
    S5NumberPrinter(String name) {
        super(name);
    }

    public void run() {
        for (int number = 1; number <= 5; number++) {
            System.out.println(getName() + ": " + number);
        }
    }
}

public class S5Q10 {
    public static void main(String[] args) throws InterruptedException {
        Thread thread1 = new S5NumberPrinter("Thread1");
        Thread thread2 = new S5NumberPrinter("Thread2");
        Thread thread3 = new S5NumberPrinter("Thread3");
        thread1.start();
        thread1.join();
        thread2.start();
        thread2.join();
        thread3.start();
        thread3.join();
        System.out.println("All threads have completed execution.");
    }
}