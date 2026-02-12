package SectionB.BankingSystem.Model.atm;

import SectionB.BankingSystem.Model.service.Bank;
import SectionB.BankingSystem.Model.Model.Account;
import java.util.Scanner;

public class ATM {


    private Bank bank;
    private static final double DAILY_LIMIT = 200000;

    private Scanner scanner = new Scanner(System.in);


    public ATM(Bank bank) {
        this.bank = bank;
    }


    public void start() {

        while (true) {

            Account account = login();

            if (account != null) {
                showMenu(account);
            } else {
                System.out.println("Authentication failed.");
            }

            System.out.println("\nNext customer...\n");
        }
    }

    public Account login() {

        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine();

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        return bank.authenticate(accNumber, pin);
    }


    public void showMenu(Account account) {

        int choice;

        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Exit");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Balance: " + account.checkBalance());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    processWithdrawal(account, amount);
                    break;

                case 3:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 3);
    }


    public void processWithdrawal(Account account, double amount) {

        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Withdrawal failed.");
        }
    }
}
