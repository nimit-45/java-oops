public class S2Q01 {
    static class Student {
        private int rollNumber;
        private String name;
        private int marks1, marks2, marks3;

        Student(int rollNumber, String name, int marks1, int marks2, int marks3) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.marks1 = marks1;
            this.marks2 = marks2;
            this.marks3 = marks3;
        }

        public int getRollNumber() {
            return rollNumber;
        }

        public String getName() {
            return name;
        }

        public int getMarks1() {
            return marks1;
        }

        public int getMarks2() {
            return marks2;
        }

        public int getMarks3() {
            return marks3;
        }

        public int getTotal() {
            return marks1 + marks2 + marks3;
        }

        public double getPercentage() {
            return getTotal() / 3.0;
        }

        public char getGrade() {
            double percentage = getPercentage();
            if (percentage >= 90)
                return 'A';
            if (percentage >= 75)
                return 'B';
            if (percentage >= 60)
                return 'C';
            return 'D';
        }

        public void display() {
            System.out.println("Roll Number: " + getRollNumber());
            System.out.println("Name: " + getName());
            System.out.println("Total Marks: " + getTotal() + " / 300");
            System.out.println("Percentage: " + getPercentage() + "%");
            System.out.println("Grade: " + getGrade());
        }
    }

    public static void main(String[] args) {
        Student student = new Student(101, "Rohit", 85, 90, 80);
        student.display();
    }
}
