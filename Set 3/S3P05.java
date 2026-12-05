
class Account {
    protected double balance;
    protected String accountNumber;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid amount!");
        } else {
            System.out.println("Deposited Successful!");
            balance += amount;
        }
    }

    // Overloaded deposit()
    public void deposit(double amount, String description) {
        if (amount <= 0) {
            System.out.println("Enter a valid amount!");
        } else {
            balance += amount;
            System.out.println("Deposited: " + description);
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid Amount!");
        } else {
            System.out.println("Withdrawal Successful!");
            balance -= amount;
        }
    }

    public void calculateInterest() {
        System.out.println("No interest applicable.");
    }
}

class SavingsAccount extends Account {
    private int min_balance = 1500;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= min_balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Rejected: Must maintain minimum balance of " + min_balance);
        }
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.05;
        balance += interest;
        System.out.println("Interest Added: " + interest);
    }
}

class CurrentAccount extends Account {
    private double limit = 5000.0;

    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= (balance + limit)) {
            balance -= amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Rejected: Exceeds overdraft limit of " + limit);
        }
    }
}

void main() {
    CurrentAccount a1 = new CurrentAccount("CA101", 7000);
    SavingsAccount a2 = new SavingsAccount("SA101", 50000);

    Account[] accounts = {a1, a2};

    for (Account a : accounts) {
        System.out.println("\nAccount Number: " + a.accountNumber);

        a.deposit(5000);
        a.deposit(1000, "Online Transfer");
        a.withdraw(15000);
        a.calculateInterest();

        System.out.println("Final Balance: " + a.balance);
    }
}
