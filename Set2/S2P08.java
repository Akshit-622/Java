import java.util.ArrayList;
import java.util.HashMap;

class Course {
    String code, name;
    int capacity;

    Course(String code, String name, int capacity) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
    }
}

class CourseStudent {
    String id, name;

    CourseStudent(String id, String name) {
        this.id = id;
        this.name = name;
    }
}

class RegistrationSystem {
    private HashMap<String, Course> courses = new HashMap<>();
    private HashMap<String, ArrayList<CourseStudent>> enrolled = new HashMap<>();

    void addCourse(Course c) {
        if (courses.containsKey(c.code))
            System.out.println("Course already exists.");
        else {
            courses.put(c.code, c);
            enrolled.put(c.code, new ArrayList<>());
        }
    }

    void register(String code, CourseStudent s) {
        Course c = courses.get(code);
        if (c == null) {
            System.out.println("Course not found.");
            return;
        }
        ArrayList<CourseStudent> list = enrolled.get(code);
        for (CourseStudent old : list)  
            if (old.id.equals(s.id)) {
                System.out.println("Already registered.");
                return;
            }
        if (list.size() >= c.capacity) {
            System.out.println("Course is full.");
            return;
        }
        list.add(s);
        System.out.println(s.name + " registered in " + code);
    }

    void display(String code) {
        if (!courses.containsKey(code)) {
            System.out.println("Course not found.");
            return;
        }
        System.out.println(courses.get(code).name + ":");
        for (CourseStudent s : enrolled.get(code))
            System.out.println(s.id + " - " + s.name);
    }
}

void main() {
    RegistrationSystem r = new RegistrationSystem();
    r.addCourse(new Course("JAVA101", "Java Programming", 2));
    r.addCourse(new Course("DB101", "Database Basics", 3));

    CourseStudent a = new CourseStudent("S01", "ABC");
    r.register("JAVA101", a);
    r.register("JAVA101", new CourseStudent("S02", "XYZ"));
    r.register("JAVA101", a);
    r.register("JAVA101", new CourseStudent("S03", "DEF"));
    r.register("DB101", a);
    r.display("JAVA101");
    r.display("DB101");
}
