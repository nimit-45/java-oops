public class S4Q06 {
    public static <T extends Comparable<T>> T findMaximum(T first, T second, T third) {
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
        System.out.println("Maximum Integer: " + findMaximum(18, 42, 27));
        System.out.println("Maximum Double: " + findMaximum(3.5, 8.2, 6.1));
        System.out.println("Maximum String: " + findMaximum("Apple", "Orange", "Banana"));
    }
}
