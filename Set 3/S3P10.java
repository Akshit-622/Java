abstract class Payment {
    private String name;
    private String month;

    public Payment(String name, String month) {
        this.name = name;
        this.month = month;
    }

    public abstract void processPayment(double amount);

    public abstract void processPayment(double amount, int id);
}

class CreditCardPayment extends Payment {
    public CreditCardPayment(String name, String month) {
        super(name, month);
    }

    @Override
    public void processPayment(double amount) {
        if (amount > 0) {
            System.out.println("Amount: " + amount + "Paid using Credit Card.");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    @Override
    public void processPayment(double amount, int id) {
        if (amount > 0 && id != 0) {
            System.out.println("----Transaction Summary---");
            System.out.println("Transaction ID: " + id + " \nAmount: " + amount + " \nMethod: Paid using Credit Card.");
        } else {
            System.out.println("Invalid Transaction ID");
        }
    }
}

class UPIPayment extends Payment {
    public UPIPayment(String name, String month) {
        super(name, month);
    }

    @Override
    public void processPayment(double amount) {
        if (amount > 0) {
            System.out.println("----Transaction Summary---");
            System.out.println("Amount: " + amount + " \nMethod: Paid using UPI.");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    @Override
    public void processPayment(double amount, int id) {
        if (amount > 0 && id != 0) {
            System.out.println("----Transaction Summary---");
            System.out.println("Transaction ID: " + id + " \nAmount: " + amount + " \nMethod: Paid using UPI.");
        } else {
            System.out.println("Invalid Transaction ID");
        }
    }
}

class NetBankingPayment extends Payment {
    public NetBankingPayment(String name, String month) {
        super(name, month);
    }

    @Override
    public void processPayment(double amount) {
        if (amount > 0) {
            System.out.println("----Transaction Summary---");
            System.out.println("Amount: " + amount + " \nMethod: Paid using Net Banking.");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    @Override
    public void processPayment(double amount, int id) {
        if (amount > 0 && id != 0) {
            System.out.println("----Transaction Summary---");
            System.out.println("Transaction ID: " + id + " \nAmount: " + amount + " \nMethod: Paid using Net Banking.");
        } else {
            System.out.println("Invalid Transaction ID");
        }
    }
}

void main() {
    CreditCardPayment p1 = new CreditCardPayment("ABC", "January");
    UPIPayment p2 = new UPIPayment("XYZ", "March");
    NetBankingPayment p3 = new NetBankingPayment("axy", "June");
    Payment[] arr = new Payment[] { p1, p2, p3 };
    double[] amounts = { 5000, 2500, 8000 };
    int[] ids = { 101, 102, 103 };
    for (int i = 0; i < arr.length; i++) {
        if (i == 1) {
            arr[i].processPayment(amounts[i]);
        } else {
            arr[i].processPayment(amounts[i], ids[i]);
        }
    }
}
