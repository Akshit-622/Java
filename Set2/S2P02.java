import java.util.Scanner;

class BankAccount {
    private int number;
    private String holder;
    private double balance;

    BankAccount(int number, String holder) {
        this(number, holder,balance=0);
    }

    BankAccount(int number, String holder, double balance) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0)
            System.out.println("Enter a positive amount.");
        else
            balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= 0)
            System.out.println("Enter a positive amount.");
        else if (amount > balance)
            System.out.println("Insufficient balance.");
        else
            balance -= amount;
    }

    void displayBalance() {
         System.out.println( "Account Number: " + number );
        System.out.println( "Account Holder: " + holder );
        System.out.println( "Account Balance: " + balance );
    }
}

void main() {
    Scanner sc = new Scanner(System.in);
    BankAccount a1 = new BankAccount(1001, "abc");
    BankAccount a2 = new BankAccount(1002, "xyz", 1000);
    a1.deposit(2000);
    a2.withdraw(500);
    a1.displayBalance();
    a2.displayBalance();
    sc.close();
}
