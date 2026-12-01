public class S2Q03 {
    static class Employee {
        private int id;
        private String name;
        private double basicSalary;

        Employee(int id, String name, double basicSalary) {
            this.id = id;
            this.name = name;
            this.basicSalary = basicSalary;
        }

        public double getGrossSalary() {
            double bonus = basicSalary > 50000 ? basicSalary * 0.05 : 0;
            return basicSalary + basicSalary * 0.20 + basicSalary * 0.10 + bonus;
        }

        public void display() {
            System.out.println("ID: " + id + ", Name: " + name
                    + ", Basic Salary: " + basicSalary
                    + ", Gross Salary: " + getGrossSalary());
        }

        public static Employee higherPaid(Employee first, Employee second) {
            if (first.getGrossSalary() >= second.getGrossSalary())
                return first;
            return second;
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Rohit", 40000);
        Employee e2 = new Employee(2, "Vasu", 60000);
        Employee e3 = new Employee(3, "Ravi", 50000);
        e1.display();
        e2.display();
        e3.display();
        System.out.println("Higher gross salary: "
                + Employee.higherPaid(e1, e2).getGrossSalary());
    }
}
