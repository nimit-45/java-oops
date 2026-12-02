import java.util.HashSet;

public class S2Q06 {
    static class Student {
        private int registrationNumber;
        private String name;

        Student(int registrationNumber, String name) {
            this.registrationNumber = registrationNumber;
            this.name = name;
        }

        public boolean equals(Object other) {
            if (this == other)
                return true;
            if (!(other instanceof Student))
                return false;
            Student student = (Student) other;
            return registrationNumber == student.registrationNumber;
        }

        public int hashCode() {
            return registrationNumber;
        }

        public String toString() {
            return registrationNumber + " - " + name;
        }
    }

    public static void main(String[] args) {
        HashSet<Student> students = new HashSet<>();
        Student s1 = new Student(101, "Rohit");
        Student s2 = new Student(101, "Rohit Sharma");
        Student s3 = new Student(102, "Sara");
        students.add(s1);
        students.add(s2);
        students.add(s3);
        System.out.println("Registered students:");
        for (Student student : students)
            System.out.println(student);
        System.out.println("Registration 101 already present: " + students.contains(s2));
    }
}
