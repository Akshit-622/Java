class SalaryEmployee {
    private int id;
    private String name;
    private double basic;

    SalaryEmployee(int id, String name, double basic) {
        this.id = id; this.name = name; this.basic = Math.max(0, basic);
    }
    double gross() {
        return basic + basic * 0.20 + basic * 0.10 + (basic > 50000 ? basic * 0.05 : 0);
    }
    void display() {
       System.out.println( "Employee ID : " + id );
        System.out.println( "Name        : " + name );
        System.out.println( "Basic Salary: Rs. " + basic );
        System.out.println( "Gross Salary: Rs. " + gross() );
        }
    String getName() { return name; }
    static SalaryEmployee higher(SalaryEmployee a, SalaryEmployee b) {
        return a.gross() >= b.gross() ? a : b;
    }
}

void main() {
    SalaryEmployee e1 = new SalaryEmployee(1, "abc", 45000);
    SalaryEmployee e2 = new SalaryEmployee(2, "def", 60000);
    SalaryEmployee e3 = new SalaryEmployee(3, "xyz", 75000);

    e1.display(); e2.display(); e3.display();
    SalaryEmployee highest = SalaryEmployee.higher(SalaryEmployee.higher(e1, e2), e3);
    System.out.println("Highest gross salary: " + highest.getName());
}
