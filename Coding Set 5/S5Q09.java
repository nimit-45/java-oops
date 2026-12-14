class S5NumberBuffer {
    private int value;
    private boolean full;

    synchronized void put(int value) throws InterruptedException {
        while (full) {
            wait();
        }
        this.value = value;
        full = true;
        System.out.println("Produced: " + value);
        notifyAll();
    }

    synchronized int take() throws InterruptedException {
        while (!full) {
            wait();
        }
        int result = value;
        full = false;
        System.out.println("Consumed: " + result);
        notifyAll();
        return result;
    }
}

class S5Producer extends Thread {
    private S5NumberBuffer buffer;

    S5Producer(S5NumberBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int number = 1; number <= 5; number++) {
                buffer.put(number);
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}

class S5Consumer extends Thread {
    private S5NumberBuffer buffer;

    S5Consumer(S5NumberBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int count = 1; count <= 5; count++) {
                buffer.take();
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}

public class S5Q09 {
    public static void main(String[] args) throws InterruptedException {
        S5NumberBuffer buffer = new S5NumberBuffer();
        Thread producer = new S5Producer(buffer);
        Thread consumer = new S5Consumer(buffer);
        consumer.start();
        producer.start();
        producer.join();
        consumer.join();
    }
}