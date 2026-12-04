class Student {
    private int roll_no;
    private String studentName;
    private float m1, m2, m3;
    private float sum;
    private float Percentage;
    private String Grade;

    Student(int roll, String name, float a, float b, float c) {
        roll_no = roll;
        studentName = name;
        m1 = a;
        m2 = b;
        m3 = c;

        System.out.println("roll_no No: " + roll);
        System.out.println("Student Name: " + name);
        System.out.println("Marks 1: " + a);
        System.out.println("Marks 2: " + b);
        System.out.println("Marks 3: " + c);
    }

    public int getroll_No() {
        return roll_no;
    }

    public String getName() {
        return studentName;
    }

    public float getMarks1() {
        return m1;
    }

    public float getMarks2() {
        return m2;
    }

    public float getMarks3() {
        return m3;
    }

    public void result() {
        sum = m1 + m2 + m3;
        System.out.println("Total Marks: " + sum + " / 300");

        Percentage = (sum / 300) * 100;
        System.out.println("Percentage: " + Percentage + "%");

        if (Percentage >= 90) {
            Grade = "A";
        } else if (Percentage >= 75) {
            Grade = "B";
        } else if (Percentage >= 60) {
            Grade = "C";
        } else {
            Grade = "D";
        }

        System.out.println("Grade: " + Grade);
    }
}

void main(){
    System.out.println("Student Details:");

        Student s1 = new Student(1, "XYZ", 53, 87, 98);
        s1.result();
}
