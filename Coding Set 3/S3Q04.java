class A {
    void show(Object x) {
        System.out.println("A-Object");
    }
}

class B extends A {
    @Override
    void show(Object x) {
        System.out.println("B-Object");
    }

    void show(String x) {
        System.out.println("B-String");
    }
}

public class S3Q04 {
    public static void main(String[] args) {
        A a = new B();
        String text = "hello";
        Object object = text;
        a.show(text);
        a.show(object);
        a.show(null);
    }
}
