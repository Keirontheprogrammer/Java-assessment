package SectionB.BankingSystem.Model;

import SectionB.BankingSystem.Model.Model.Account;
import SectionB.BankingSystem.Model.service.Bank;
import SectionB.BankingSystem.Model.atm.ATM;


public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank("Tamas Bank");


        bank.addAccount(new Account("1001", "1234", 500000));
        bank.addAccount(new Account("1002", "5678", 300000));

        ATM atm = new ATM(bank);

        atm.start();
    }
}