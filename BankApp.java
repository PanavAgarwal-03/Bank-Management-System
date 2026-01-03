import model.*;
import repository.*;
import service.BankService;

import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        BankService bankService =
                new BankService(new JdbcAccountRepository());

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== BANK MENU ======");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Account Number: ");
                        int accNo = sc.nextInt();

                        sc.nextLine(); 
                        System.out.print("Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Initial Balance: ");
                        double bal = sc.nextDouble();

                        System.out.print("Account Type (1-Savings, 2-Current): ");
                        int type = sc.nextInt();

                        Account acc = (type == 1)
                                ? new SavingsAccount(accNo, name, bal)
                                : new CurrentAccount(accNo, name, bal);

                        bankService.create(acc);
                        System.out.println("Account Created");
                        break;

                    case 2:
                        System.out.print("Account Number: ");
                        accNo = sc.nextInt();

                        System.out.print("Deposit Amount: ");
                        double dep = sc.nextDouble();

                        bankService.deposit(accNo, dep);
                        System.out.println("Amount Deposited");
                        break;

                    case 3:
                        System.out.print("Account Number: ");
                        accNo = sc.nextInt();

                        System.out.print("Withdraw Amount: ");
                        double wd = sc.nextDouble();

                        bankService.withdraw(accNo, wd);
                        System.out.println("Withdrawal Successful");
                        break;

                    case 4:
                        System.out.print("Account Number: ");
                        accNo = sc.nextInt();

                        bankService.showBalance(accNo);
                        break;

                    case 5:
                        System.out.println("👋 Thank you!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
