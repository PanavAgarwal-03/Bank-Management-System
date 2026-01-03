package model;

public abstract class Account {

    private int accountNumber;
    private String holderName;
    protected double balance;

    protected Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Invalid deposit");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Invalid withdraw");
        if (balance - amount < getMinimumBalance())
            throw new IllegalStateException("Minimum balance violation");

        balance -= amount;
    }

    public abstract double calculateInterest();
    public abstract double getMinimumBalance();
    public abstract String getAccountType();

    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
}
