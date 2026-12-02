import java.util.ArrayList;
import java.util.HashMap;

public class S2Q08 {
    static class Course {
        private String code;
        private String name;
        private int capacity;

        Course(String code, String name, int capacity) {
            this.code = code;
            this.name = name;
            this.capacity = capacity;
        }

        public String getCode() {
            return code;
        }

        public int getCapacity() {
            return capacity;
        }

        public String getName() {
            return name;
        }
    }

    static class Student {
        private String id;
        private String name;

        Student(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public String getId() {
            return id;
        }

        public String toString() {
            return id + " - " + name;
        }
    }

    static class RegistrationSystem {
        private HashMap<String, Course> courses = new HashMap<>();
        private HashMap<String, ArrayList<Student>> enrolled = new HashMap<>();

        public boolean addCourse(Course course) {
            String code = course.getCode();
            if (courses.containsKey(code))
                return false;
            courses.put(code, course);
            enrolled.put(code, new ArrayList<Student>());
            return true;
        }

        public boolean register(String code, Student student) {
            Course course = courses.get(code);
            if (course == null)
                return false;
            ArrayList<Student> list = enrolled.get(code);
            for (Student current : list) {
                if (current.getId().equals(student.getId()))
                    return false;
            }
            if (list.size() >= course.getCapacity())
                return false;
            list.add(student);
            return true;
        }

        public void displayStudents(String code) {
            Course course = courses.get(code);
            if (course == null) {
                System.out.println("Course not found.");
                return;
            }
            System.out.println(course.getName() + " students:");
            for (Student student : enrolled.get(code))
                System.out.println(student);
        }
    }

    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();
        system.addCourse(new Course("CS101", "Java Programming", 2));
        Student aamir = new Student("S1", "Aamir");
        Student sara = new Student("S2", "Sara");
        System.out.println("Aamir registration: " + system.register("CS101", aamir));
        System.out.println("Duplicate registration: " + system.register("CS101", aamir));
        System.out.println("Sara registration: " + system.register("CS101", sara));
        system.displayStudents("CS101");
    }
}
