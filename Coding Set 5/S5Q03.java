public class S5Q03 {
    public static <T extends Comparable<T>> T findMax(T first, T second, T third) {
        T maximum = first;
        if (second.compareTo(maximum) > 0) {
            maximum = second;
        }
        if (third.compareTo(maximum) > 0) {
            maximum = third;
        }
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println("Largest integer: " + findMax(12, 7, 25));
        System.out.println("Largest double: " + findMax(4.5, 8.2, 6.1));
        System.out.println("Largest string: " + findMax("apple", "pear", "orange"));
    }
}