
import java.util.Scanner;

class Employee {

    int employeeId;
    String employeeName;
    double basicSalary;
    double bonus;

    void acceptDetails(Scanner sc) {

        employeeId = sc.nextInt();
        sc.nextLine();

        employeeName = sc.nextLine();

        basicSalary = sc.nextDouble();
        bonus = sc.nextDouble();
    }

    double calculateTotalSalary() {
        return basicSalary + bonus;
    }

    void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + (int) basicSalary);
        System.out.println("Bonus: " + (int) bonus);
        System.out.println("Total Salary: " + (int) calculateTotalSalary());
    }
}

public class EmployeeSalary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        emp.acceptDetails(sc);

        emp.displayDetails();

        sc.close();
    }
}
