class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor");
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Employee extends Person {
    int employeeId;
    double salary;

    Employee(String name, int age, int employeeId, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
        System.out.println("Employee constructor");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Employee ID: " + employeeId + ", Salary: " + salary);
    }
}

class Developer extends Employee {
    String language;
    String projectName;

    Developer(String name, int age, int employeeId, double salary, String language, String projectName) {
        super(name, age, employeeId, salary);
        this.language = language;
        this.projectName = projectName;
        System.out.println("Developer constructor");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Language: " + language + ", Project: " + projectName);
    }
}

public class S3Q01 {
    public static void main(String[] args) {
        Developer developer = new Developer("Rohit", 21, 101, 45000, "Java", "Library App");
        developer.display();
    }
}
