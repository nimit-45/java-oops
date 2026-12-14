import java.util.ArrayList;

class S5PracticeStack<T> {
    private ArrayList<T> items = new ArrayList<T>();

    void push(T item) {
        items.add(item);
    }

    T pop() {
        if (isEmpty()) {
            return null;
        }
        return items.remove(items.size() - 1);
    }

    T peek() {
        if (isEmpty()) {
            return null;
        }
        return items.get(items.size() - 1);
    }

    boolean isEmpty() {
        return items.isEmpty();
    }
}

public class S5Q04 {
    public static void main(String[] args) {
        S5PracticeStack<Integer> numbers = new S5PracticeStack<Integer>();
        numbers.push(10);
        numbers.push(20);
        System.out.println("Integer stack top: " + numbers.peek());
        System.out.println("Popped integer: " + numbers.pop());
        System.out.println("Popped integer: " + numbers.pop());
        if (numbers.pop() == null) {
            System.out.println("Cannot pop from an empty integer stack");
        }
        S5PracticeStack<String> words = new S5PracticeStack<String>();
        words.push("first");
        words.push("second");
        System.out.println("String stack top: " + words.peek());
        System.out.println("Popped string: " + words.pop());
        System.out.println("Is string stack empty? " + words.isEmpty());
    }
}