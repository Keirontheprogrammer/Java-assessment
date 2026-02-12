package SectionB.BankingSystem.Model.service;

import SectionB.BankingSystem.Model.Model.Account;
import java.util.ArrayList;

public class Bank {


    private String name;
    private ArrayList<Account> accounts;


    public Bank(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }


    public void addAccount(Account account) {
        accounts.add(account);
    }


    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }


    public Account authenticate(String accountNumber, String pin) {

        Account account = findAccount(accountNumber);

        if (account != null && account.validatePin(pin)) {
            return account;
        }

        return null;
    }


    public double getTotalWithdrawalForDay() {

        double total = 0;

        for (Account acc : accounts) {
            total += acc.getDailyWithdrawnAmount();
        }

        return total;
    }
}
