abstract class Employee1 {
    private String name;
    private String employeeId;

    public Employee1(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.printf("Salary: %.2f%n", calculateSalary());
    }
}

class PermanentEmployee1 extends Employee1 {
    private double basicSalary;
    private double hra;
    private double da;

    public PermanentEmployee1(String name, String employeeId, double basicSalary, double hra, double da) {
        super(name, employeeId);
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
    }

    public double calculateSalary() {
        return basicSalary + hra + da;
    }
}

class ContractEmployee1 extends Employee1 {
    private double hoursWorked;
    private double hourlyRate;

    public ContractEmployee1(String name, String employeeId, double hoursWorked, double hourlyRate) {
        super(name, employeeId);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class S4Q01 {
    public static void main(String[] args) {
        Employee1 permanent = new PermanentEmployee1("Asha", "P101", 30000, 5000, 2500);
        Employee1 contract = new ContractEmployee1("Ravi", "C205", 80, 400);
        permanent.displayDetails();
        System.out.println();
        contract.displayDetails();
    }
}
