class S5PracticePair<K, V> {
    private K key;
    private V value;

    S5PracticePair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() {
        return key;
    }

    V getValue() {
        return value;
    }
}

public class S5Q05 {
    public static void main(String[] args) {
        S5PracticePair<Integer, String> student = new S5PracticePair<Integer, String>(101, "Asha");
        S5PracticePair<Integer, Double> employee = new S5PracticePair<Integer, Double>(5001, 45000.0);
        System.out.println("Student roll number: " + student.getKey());
        System.out.println("Student name: " + student.getValue());
        System.out.println("Employee ID: " + employee.getKey());
        System.out.println("Employee salary: " + employee.getValue());
    }
}