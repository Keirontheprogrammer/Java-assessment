package SectionB.BankingSystem.Model.Model;

public class Account {


    private String accountNumber;
    private String pin;
    private double balance;
    private double dailyWithdrawnAmount;

    private static final double DAILY_LIMIT = 200000;


    public Account(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
        this.dailyWithdrawnAmount = 0;
    }


    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }


    public double checkBalance() {
        return balance;
    }


    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        if (balance < amount) {
            System.out.println("Insufficient funds.");
            return false;
        }

        if (dailyWithdrawnAmount + amount > DAILY_LIMIT) {
            System.out.println("Daily withdrawal limit exceeded.");
            return false;
        }

        balance -= amount;
        dailyWithdrawnAmount += amount;

        return true;
    }


    public double getDailyWithdrawnAmount() {
        return dailyWithdrawnAmount;
    }


    public void resetDailyWithdrawal() {
        dailyWithdrawnAmount = 0;
    }


    public String getAccountNumber() {
        return accountNumber;
    }
}
