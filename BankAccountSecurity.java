
import java.util.Scanner;

class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private double balance;

    BankAccount(String number, String name, double initialBalance) {
        accountNumber = number;
        accountHolderName = name;
        balance = initialBalance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful");
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        }
    }

    double getBalance() {
        return balance;
    }

    void displayDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Final Balance: " + (int) balance);
    }
}

public class BankAccountSecurity {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String number = sc.nextLine();
        String name = sc.nextLine();
        double initialBalance = sc.nextDouble();
        double depositAmount = sc.nextDouble();
        double withdrawalAmount = sc.nextDouble();

        BankAccount account = new BankAccount(number, name, initialBalance);

        account.deposit(depositAmount);
        account.withdraw(withdrawalAmount);

        account.displayDetails();
    }
}
