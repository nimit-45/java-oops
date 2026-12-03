abstract class Shape {
    abstract double area();

    abstract double perimeter();

    boolean compareArea(Shape other) {
        return area() > other.area();
    }

    boolean compareArea(double numericArea) {
        return area() > numericArea;
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    Circle(double diameter, boolean useDiameter) {
        this.radius = useDiameter ? diameter / 2 : diameter;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    private double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    Rectangle(double side) {
        this(side, side);
    }

    @Override
    double area() {
        return length * width;
    }

    @Override
    double perimeter() {
        return 2 * (length + width);
    }
}

class Triangle extends Shape {
    private double a, b, c;

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    double perimeter() {
        return a + b + c;
    }
}

public class S3Q08 {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(3), new Rectangle(4, 6), new Triangle(3, 4, 5) };
        for (int i = 0; i < shapes.length - 1; i++) {
            for (int j = i + 1; j < shapes.length; j++) {
                if (shapes[i].area() < shapes[j].area()) {
                    Shape temp = shapes[i];
                    shapes[i] = shapes[j];
                    shapes[j] = temp;
                }
            }
        }
        for (Shape shape : shapes)
            System.out.println(
                    shape.getClass().getSimpleName() + " area: " + shape.area() + ", perimeter: " + shape.perimeter());
        System.out.println("First shape has larger area than second: " + shapes[0].compareArea(shapes[1]));
        System.out.println("First shape area exceeds 20: " + shapes[0].compareArea(20));
    }
}
