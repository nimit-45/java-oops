interface Drawable3 {
    void draw();
}

abstract class Shape3 {
    public abstract double calculateArea();

    public void display() {
        System.out.printf("Area: %.2f%n", calculateArea());
    }
}

class Circle3 extends Shape3 implements Drawable3 {
    private double radius;

    public Circle3(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public void draw() {
        System.out.println("Drawing a circle.");
    }
}

class Rectangle3 extends Shape3 implements Drawable3 {
    private double length;
    private double width;

    public Rectangle3(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public void draw() {
        System.out.println("Drawing a rectangle.");
    }
}

public class S4Q03 {
    public static void main(String[] args) {
        Circle3 circle = new Circle3(5);
        circle.draw();
        circle.display();
        Rectangle3 rectangle = new Rectangle3(4, 6);
        rectangle.draw();
        rectangle.display();
    }
}
