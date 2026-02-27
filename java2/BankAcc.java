class BankAccount {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        balance -= amount;
    }
}

public class BankAcc {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.accountHolder = "XYZ";
        b.balance = 1000;

        b.deposit(500);
        b.withdraw(200);

        System.out.println("Account Holder = " + b.accountHolder);
        System.out.println("Balance = " + b.balance);
    }
}
