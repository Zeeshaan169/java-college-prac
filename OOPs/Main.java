class BankAccount {
    // private: cannot be accessed directly from outside the class
    private String holderName;
    private double balance;

    public BankAccount(String holderName, double initialBalance) {
        this.holderName = holderName;
        this.balance = Math.max(initialBalance, 0);
    }

    // Getters: controlled read access
    public String getHolderName() { return holderName; }
    public double getBalance()    { return balance; }

    // Setter with validation
    public void setHolderName(String holderName) {
        if (holderName != null && !holderName.isBlank()) {
            this.holderName = holderName;
        }
    }

    // Behaviour that protects the data
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
        else System.out.println("Invalid deposit amount");
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
        else System.out.println("Invalid or insufficient funds");
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Zeeshaan", 1000);

        // acc.balance = -5000;   // compile error: balance is private
        acc.deposit(500);
        acc.withdraw(200);
        acc.withdraw(5000);       // rejected by validation

        System.out.println(acc.getHolderName() + " has " + acc.getBalance());
    }
}