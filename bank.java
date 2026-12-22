
import java.util.Scanner;

class Bank {

    private String name;
    private String accountNumber;
    private double balance;
    private int upiPin;

    // Constructor
    Bank(String name, String accountNumber, double balance, int upiPin) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.upiPin = upiPin;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // UPI Payment
    public boolean upiPayment(Bank receiver, int enteredPin, double amount) {

        if (enteredPin != upiPin) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
            return false;
        }

        if (amount <= 0) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid Amount");
            return false;
        }

        if (balance < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance");
            return false;
        }

        balance = balance - amount;
        receiver.balance = receiver.balance + amount;

        System.out.println("UPI Transaction Successful");
        System.out.println();
        System.out.println("Sender: " + name);
        System.out.println("Receiver: " + receiver.name);
        System.out.println("Transferred Amount: " + (int)amount);
        System.out.println("Sender Balance: " + (int)balance);
        System.out.println("Receiver Balance: " + (int)receiver.balance);

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name1 = sc.nextLine();
        String acc1 = sc.nextLine();
        double balance1 = sc.nextDouble();
        int pin1 = sc.nextInt();

        sc.nextLine();

        String name2 = sc.nextLine();
        String acc2 = sc.nextLine();
        double balance2 = sc.nextDouble();
        int pin2 = sc.nextInt();

        Bank customer1 = new Bank(name1, acc1, balance1, pin1);
        Bank customer2 = new Bank(name2, acc2, balance2, pin2);

        int enteredPin = sc.nextInt();
        double amount = sc.nextDouble();

        boolean success = customer1.upiPayment(customer2, enteredPin, amount);

        if (!success) {
            System.out.println();
            System.out.println("Sender Balance: " + (int)customer1.balance);
            System.out.println("Receiver Balance: " + (int)customer2.balance);
        }

        sc.close();
    }
}
