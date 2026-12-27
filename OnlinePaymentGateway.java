
import java.util.Scanner;

class Payment {

    double processPayment(double amount) {
        return amount;
    }
}

class UPIPayment extends Payment {

    @Override
    double processPayment(double amount) {
        return amount + (amount * 0.01);
    }
}

class CardPayment extends Payment {

    @Override
    double processPayment(double amount) {
        return amount + (amount * 0.02);
    }
}

public class OnlinePaymentGateway {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        double amount = sc.nextDouble();

        Payment payment;

        double charge;

        if (type.equalsIgnoreCase("UPI")) {
            payment = new UPIPayment();
            charge = amount * 0.01;
        } else {
            payment = new CardPayment();
            charge = amount * 0.02;
        }

        double finalAmount = payment.processPayment(amount);

        System.out.println("Payment Method: " + type.toUpperCase());
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + finalAmount);
    }
}
