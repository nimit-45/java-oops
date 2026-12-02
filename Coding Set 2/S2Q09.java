import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class S2Q09 {
    static class Employee {
        private int id;
        private String name;
        private String department;
        private double salary;

        Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String getDepartment() {
            return department;
        }

        public String toString() {
            return id + " | " + name + " | " + department + " | " + salary;
        }
    }

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Aamir", "IT", 60000));
        employees.add(new Employee(2, "Sara", "HR", 52000));
        employees.add(new Employee(3, "Ravi", "IT", 75000));
        employees.add(new Employee(4, "Meera", "Sales", 48000));
        employees.add(new Employee(5, "Zoya", "HR", 90000));

        Collections.sort(employees, new Comparator<Employee>() {
            public int compare(Employee a, Employee b) {
                return Double.compare(a.salary, b.salary);
            }
        });
        System.out.println("Salary ascending:");
        for (Employee employee : employees)
            System.out.println(employee);

        Collections.sort(employees, new Comparator<Employee>() {
            public int compare(Employee a, Employee b) {
                return a.name.compareToIgnoreCase(b.name);
            }
        });
        System.out.println("Name alphabetical:");
        for (Employee employee : employees)
            System.out.println(employee);

        System.out.println("IT department:");
        for (Employee employee : employees) {
            if (employee.getDepartment().equalsIgnoreCase("IT"))
                System.out.println(employee);
        }

        Collections.sort(employees, new Comparator<Employee>() {
            public int compare(Employee a, Employee b) {
                return Double.compare(b.salary, a.salary);
            }
        });
        System.out.println("Top three highest-paid:");
        for (int i = 0; i < 3 && i < employees.size(); i++) {
            System.out.println(employees.get(i));
        }
    }
}
