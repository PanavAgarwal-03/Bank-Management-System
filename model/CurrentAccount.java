package model;

public class CurrentAccount extends Account {

    public CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public double calculateInterest() {
        return 0; // no interest
    }

    @Override
    public double getMinimumBalance() {
        return 0; // overdraft allowed if needed later
    }

    @Override
    public String getAccountType() {
        return "CURRENT";
    }
}
