
abstract class Employee {
    private int id;
    private double salary;

    public Employee(int id, double salary) {
        this.id = id;
        this.salary = salary;
    }

    public abstract double calculateSalary();

    public double get_salary() {
        return salary;
    }

    public void Display() {
        System.out.println("Employee Payroll");
        System.out.println("Employee_ID: " + id);
        System.out.println("Basic Salary: " + salary);
    }
}

class PermanentEmployee extends Employee {
    public PermanentEmployee(int id, double salary) {
        super(id, salary);
    }

    @Override
    public double calculateSalary() {
        return (get_salary() * 12);
    }

    public double calculateSalary(int bonus) {
        return (bonus * 12);
    }

    public void Display() {
        super.Display();
        System.out.println("Total Salary: " +
            (calculateSalary() + calculateSalary(2000)));
        System.out.println("Incentive: " + calculateSalary(2000));
    }
}

class ContractEmployee extends Employee {
    private int time;

    public ContractEmployee(int id, double salary, int time) {
        super(id, salary);
        this.time = time;
    }

    @Override
    public double calculateSalary() {
        return (get_salary() * time);
    }

    public void Display() {
        super.Display();
        System.out.println("Total Salary: " + calculateSalary());
    }
}

// Newly added subclass
class CommissionEmployee extends Employee {
    private double sales;
    private double commissionRate;

    public CommissionEmployee(int id, double salary,
                              double sales, double commissionRate) {
        super(id, salary);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateSalary() {
        return get_salary() + (sales * commissionRate / 100);
    }

    public void Display() {
        super.Display();
        System.out.println("Sales: " + sales);
        System.out.println("Commission Rate: " + commissionRate + "%");
        System.out.println("Total Salary: " + calculateSalary());
    }
}

void main() {
    ContractEmployee o1 = new ContractEmployee(101, 10000, 6);
    PermanentEmployee o2 = new PermanentEmployee(102, 50000);
    CommissionEmployee o3 = new CommissionEmployee(103, 20000, 100000, 5);

    Employee[] arr = new Employee[]{o1, o2, o3};

    for (int i = 0; i < arr.length; i++) {
        System.out.println("__________________________________");
        arr[i].Display();
    }
}
