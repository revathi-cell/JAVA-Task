
import java.util.Scanner;

class Employee {

    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        basicSalary = salary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {

    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}

class Manager extends Employee {

    Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.40);
    }
}

public class EmployeeRoleSalary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();
        double salary = sc.nextDouble();

        Employee emp;

        if (type.equalsIgnoreCase("Developer")) {
            emp = new Developer(id, name, salary);
        } else {
            emp = new Manager(id, name, salary);
        }

        System.out.println("Employee Name: " + emp.employeeName);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " + emp.calculateSalary());
    }
}
