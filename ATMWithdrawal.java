
import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = sc.nextInt();
        int withdrawal = sc.nextInt();

        if (withdrawal <= 0) {
            System.out.println("Invalid Amount");
        } else if (withdrawal % 100 != 0) {
            System.out.println("Amount must be divisible by 100");
        } else if (withdrawal > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance = balance - withdrawal;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }

        sc.close();
    }
}
