
import java.util.Scanner;

public class ArmstrongNumber {

    static boolean isArmstrong(int number) {

        int original = number;
        int temp = number;
        int digits = 0;
        int sum = 0;

        if (number == 0) {
            digits = 1;
        }

        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        temp = number;

        while (temp > 0) {

            int digit = temp % 10;

            sum += (int) Math.pow(digit, digits);

            temp = temp / 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (isArmstrong(number)) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}
