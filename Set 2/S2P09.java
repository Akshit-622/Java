
// 9. Employee Directory with Sorting //
import java.util.*;

class Employee1 {
    int empNo;
    String empName;
    String dept;
    double pay;

    Employee1(int no, String name, String dep, double salary) {
        empNo = no;
        empName = name;
        dept = dep;
        pay = salary;
    }

    void display() {
        System.out.println(empNo + " " + empName + " " + dept + " " + pay);
    }
}

void main() {
    ArrayList<Employee1> staff = new ArrayList<>();

    staff.add(new Employee1(1, "abc", "IT", 40000));
    staff.add(new Employee1(4, "klm", "Sales", 50000));
    staff.add(new Employee1(2, "xyz", "HR", 45000));
    staff.add(new Employee1(3, "def", "IT", 65000));
    staff.add(new Employee1(5, "pqr", "HR", 95000));

    // Sort by salary in ascending order
    Collections.sort(staff, new Comparator<Employee1>() {
        public int compare(Employee1 a, Employee1 b) {
            return Double.compare(a.pay, b.pay);
        }
    });

    System.out.println("Employees by Salary:");

    for (Employee1 member : staff) {
        member.display();
    }

    // Sort by name alphabetically
    Collections.sort(staff, new Comparator<Employee1>() {
        public int compare(Employee1 a, Employee1 b) {
            return a.empName.compareTo(b.empName);
        }
    });

    System.out.println("\nEmployees by Name:");

    for (Employee1 member : staff) {
        member.display();
    }

    // Search employees by department
    String targetDept = "IT";

    System.out.println("\nEmployees in IT Department:");

    for (Employee1 member : staff) {
        if (member.dept.equalsIgnoreCase(targetDept)) {
            member.display();
        }
    }

    // Display top three highest-paid employees
    Collections.sort(staff, new Comparator<Employee1>() {
        public int compare(Employee1 a, Employee1 b) {
            return Double.compare(b.pay, a.pay);
        }
    });

    System.out.println("\nTop Three Highest Paid Employees:");

    for (int k = 0; k < 3 && k < staff.size(); k++) {
        staff.get(k).display();
    }
}
