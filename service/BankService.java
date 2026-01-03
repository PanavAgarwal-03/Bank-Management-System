package service;

import model.Account;
import repository.AccountRepository;

public class BankService {

    private final AccountRepository repo;

    public BankService(AccountRepository repo) {
        this.repo = repo;
    }

    public void create(Account acc) {
        repo.save(acc);
    }

    public void deposit(int accNo, double amt) {
        Account acc = repo.findByAccountNo(accNo);
        acc.deposit(amt);
        repo.update(acc);
    }

    public void withdraw(int accNo, double amt) {
        Account acc = repo.findByAccountNo(accNo);
        acc.withdraw(amt);
        repo.update(acc);
    }

    public void showBalance(int accNo) {
        System.out.println(repo.findByAccountNo(accNo).getBalance());
    }
}
