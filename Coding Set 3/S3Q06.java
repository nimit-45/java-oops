
abstract class PayrollEmployee {
    protected String name;
    protected int id;

    PayrollEmployee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();

    void printPay() {
        System.out.println(id + " " + name + " salary: " + calculateSalary());
    }
}

class PermanentEmployee extends PayrollEmployee {
    private double monthlySalary;

    PermanentEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }

    double calculateSalary(double bonus) {
        return monthlySalary + bonus;
    }
}

class ContractEmployee extends PayrollEmployee {
    private int days;
    private double dailyRate;

    ContractEmployee(String name, int id, int days, double dailyRate) {
        super(name, id);
        this.days = days;
        this.dailyRate = dailyRate;
    }

    @Override
    double calculateSalary() {
        return days * dailyRate;
    }
}

class CommissionEmployee extends PayrollEmployee {
    private double sales;
    private double commissionRate;

    CommissionEmployee(String name, int id, double sales, double commissionRate) {
        super(name, id);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    double calculateSalary() {
        return sales * commissionRate;
    }
}

public class S3Q06 {
    public static void main(String[] args) {

        PayrollEmployee[] employees = {
                new PermanentEmployee("Mina", 1, 50000),
                new ContractEmployee("Raj", 2, 20, 1500),
                new CommissionEmployee("Lee", 3, 200000, 0.08)
        };

        System.out.println("Payroll report");

        for (PayrollEmployee employee : employees) {
            employee.printPay();
        }

        PermanentEmployee permanent = (PermanentEmployee) employees[0];

        System.out.println("Permanent salary with bonus: " +
                permanent.calculateSalary(5000));
    }
}
