class S5AscendingThread extends Thread {
    public void run() {
        for (int number = 1; number <= 10; number++) {
            System.out.println(getName() + ": " + number);
        }
    }
}

class S5DescendingThread extends Thread {
    public void run() {
        for (int number = 10; number >= 1; number--) {
            System.out.println(getName() + ": " + number);
        }
    }
}

public class S5Q06 {
    public static void main(String[] args) {
        Thread first = new S5AscendingThread();
        Thread second = new S5DescendingThread();
        first.setName("Ascending thread");
        second.setName("Descending thread");
        first.start();
        second.start();
    }
}