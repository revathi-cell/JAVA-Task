 import java.util.Scanner;

public class ShoppingDiscount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double amount = sc.nextDouble();
        boolean premium = sc.nextBoolean();

        double discount = 0;
        double premiumDiscount = 0;

        if (amount < 1000) {
            discount = 0;
        } else if (amount < 5000) {
            discount = 10;
        } else if (amount < 10000) {
            discount = 20;
        } else {
            discount = 30;
        }

        double firstDiscount = amount * discount / 100;
        double finalAmount = amount - firstDiscount;

        if (premium) {
            premiumDiscount = 5;
            finalAmount = finalAmount - (finalAmount * 5 / 100);
        }

        System.out.println("Purchase Amount: " + (int)amount);
        System.out.println("Discount: " + (int)discount + "%");
        System.out.println("Premium Discount: " + (int)premiumDiscount + "%");
        System.out.println("Final Amount: " + (int)finalAmount);

        sc.close();
    }
}
