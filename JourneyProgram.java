
import java.util.Scanner;

abstract class Journey {

    abstract void startJourney();

    abstract void fuelDetails();

    abstract void speedUp();

    abstract void applyBrake();
}

class FourWheeler extends Journey {

    void startJourney() {
        System.out.println("Four Wheeler starts with Push Button");
    }

    void fuelDetails() {
        System.out.println("Fuel Type: Petrol");
    }

    void speedUp() {
        System.out.println("Speed increased using Accelerator");
    }

    void applyBrake() {
        System.out.println("Four Wheeler stops using Foot Brake");
    }
}

class TwoWheeler extends Journey {

    void startJourney() {
        System.out.println("Two Wheeler starts with Self Start Button");
    }

    void fuelDetails() {
        System.out.println("Fuel Type: Petrol");
    }

    void speedUp() {
        System.out.println("Speed increased using Throttle");
    }

    void applyBrake() {
        System.out.println("Two Wheeler stops using Hand Brake");
    }
}

class HeavyVehicle extends Journey {

    void startJourney() {
        System.out.println("Heavy Vehicle starts with Ignition Key");
    }

    void fuelDetails() {
        System.out.println("Fuel Type: Diesel");
    }

    void speedUp() {
        System.out.println("Speed increased using Accelerator");
    }

    void applyBrake() {
        System.out.println("Heavy Vehicle stops using Air Brake");
    }
}

public class JourneyProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Journey[] journeys = {
            new FourWheeler(),
            new TwoWheeler(),
            new HeavyVehicle()
        };

        System.out.println("===== JOURNEY MANAGEMENT SYSTEM =====");

        System.out.println("1. Four Wheeler");
        System.out.println("2. Two Wheeler");
        System.out.println("3. Heavy Vehicle");

        System.out.print("Select Vehicle: ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= journeys.length) {

            Journey j = journeys[choice - 1];

            System.out.println("\n===== JOURNEY DETAILS =====");

            j.fuelDetails();
            j.startJourney();
            j.speedUp();
            j.applyBrake();

        } else {
            System.out.println("Invalid Vehicle Selection");
        }

        sc.close();
    }
}
