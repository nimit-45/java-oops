class S5Box<T> {
    private T value;

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

public class S5Q02 {
    public static void main(String[] args) {
        S5Box<Integer> integerBox = new S5Box<Integer>();
        integerBox.setValue(42);
        S5Box<String> stringBox = new S5Box<String>();
        stringBox.setValue("Java");
        S5Box<Double> doubleBox = new S5Box<Double>();
        doubleBox.setValue(3.14);
        System.out.println("Integer: " + integerBox.getValue());
        System.out.println("String: " + stringBox.getValue());
        System.out.println("Double: " + doubleBox.getValue());
    }
}