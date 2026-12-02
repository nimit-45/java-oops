import java.util.PriorityQueue;

public class S2Q07 {
    static class Patient implements Comparable<Patient> {
        private int id;
        private String name;
        private int priority;
        private int arrivalNumber;

        Patient(int id, String name, int priority, int arrivalNumber) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.arrivalNumber = arrivalNumber;
        }

        public int compareTo(Patient other) {
            if (priority != other.priority)
                return priority - other.priority;
            return arrivalNumber - other.arrivalNumber;
        }

        public String toString() {
            return "Patient ID " + id + " - " + name + " - Priority " + priority;
        }
    }

    public static void main(String[] args) {
        PriorityQueue<Patient> queue = new PriorityQueue<>();
        queue.add(new Patient(1, "A", 1, 1));
        queue.add(new Patient(2, "B", 2, 2));
        queue.add(new Patient(3, "C", 1, 3));
        queue.add(new Patient(4, "D", 3, 4));
        while (!queue.isEmpty())
            System.out.println(queue.remove());
    }
}
