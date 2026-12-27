
import java.util.Scanner;

class Vehicle {

    String vehicleNumber;
    String vehicleName;
    double rentalPricePerDay;

    Vehicle(String number, String name, double price) {
        vehicleNumber = number;
        vehicleName = name;
        rentalPricePerDay = price;
    }

    double calculateRent(int days) {
        return rentalPricePerDay * days;
    }
}

class Car extends Vehicle {

    Car(String number, String name, double price) {
        super(number, name, price);
    }

    @Override
    double calculateRent(int days) {
        double rent = rentalPricePerDay * days;
        return rent + (rent * 0.10);
    }
}

class Bike extends Vehicle {

    Bike(String number, String name, double price) {
        super(number, name, price);
    }

    @Override
    double calculateRent(int days) {
        double rent = rentalPricePerDay * days;
        return rent + (rent * 0.05);
    }
}

public class VehicleRental {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        String number = sc.nextLine();
        String name = sc.nextLine();
        double price = sc.nextDouble();
        int days = sc.nextInt();

        Vehicle vehicle;

        if (type.equalsIgnoreCase("Car")) {
            vehicle = new Car(number, name, price);
        } else {
            vehicle = new Bike(number, name, price);
        }

        System.out.println("Vehicle Number: " + vehicle.vehicleNumber);
        System.out.println("Vehicle Name: " + vehicle.vehicleName);
        System.out.println("Total Rent: " + vehicle.calculateRent(days));
    }
}
