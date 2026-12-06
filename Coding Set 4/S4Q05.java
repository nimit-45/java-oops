class Box5<T> {
    private T value;

    public Box5(T value) {
        this.value = value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class S4Q05 {
    public static void main(String[] args) {
        Box5<Integer> integerBox = new Box5<>(25);
        Box5<String> stringBox = new Box5<>("Hello Java");
        Box5<Double> doubleBox = new Box5<>(12.5);
        System.out.println("Integer: " + integerBox.getValue());
        System.out.println("String: " + stringBox.getValue());
        System.out.println("Double: " + doubleBox.getValue());
    }
}
