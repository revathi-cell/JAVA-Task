
import java.util.Scanner;

abstract class Fare {

    abstract double calculateFare(int age, int distance, int peak);
}

class FareCalculator extends Fare {

    @Override
    double calculateFare(int age, int distance, int peak) {

        double fare = distance * 10;

        if (age >= 60) {
            fare = fare - (fare * 0.20);
        }

        if (peak == 1) {
            fare = fare + (fare * 0.10);
        }

        return fare;
    }
}

public class PassengerFare {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Fare obj = new FareCalculator();

        int n = sc.nextInt("enter the number of passengers: ");

        for (int i = 0; i < n; i++) {

            int age = sc.nextInt();
            int distance = sc.nextInt();
            int peak = sc.nextInt();

            double result = obj.calculateFare(age, distance, peak);

            System.out.printf("%.2f%n", result);
        }

        sc.close();
    }
}
