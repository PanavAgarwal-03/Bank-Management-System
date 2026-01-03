package model;

public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 0.04;

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public double calculateInterest() {
        return balance * INTEREST_RATE;
    }

    @Override
    public double getMinimumBalance() {
        return 1000;
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }
}
