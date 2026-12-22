
import java.util.Scanner;

class Employee {

    private String name;
    private String id;
    private double basicSalary;

    Employee(String name, String id, double basicSalary) {
        this.name = name;
        this.id = id;
        this.basicSalary = basicSalary;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    void display(String role, double allowance, double bonus) {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Role: " + role);
        System.out.println("Basic Salary: " + (int)basicSalary);
    }
}

class Developer extends Employee {

    double technicalAllowance;

    Developer(String name, String id, double basicSalary, double technicalAllowance) {
        super(name, id, basicSalary);
        this.technicalAllowance = technicalAllowance;
    }

    double calculateSalary() {
        return getBasicSalary() + technicalAllowance;
    }
}

class JavaDeveloper extends Developer {

    String skillLevel;
    double javaBonus;

    JavaDeveloper(String name, String id, double basicSalary,
                  double technicalAllowance, String skillLevel, double javaBonus) {

        super(name, id, basicSalary, technicalAllowance);
        this.skillLevel = skillLevel;
        this.javaBonus = javaBonus;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Technical Allowance: " + (int)technicalAllowance);
        System.out.println("Skill Level: " + skillLevel);
        System.out.println("Java Bonus: " + (int)javaBonus);
        System.out.println("Total Salary: " + (int)(calculateSalary() + javaBonus));
    }
}

class PythonDeveloper extends Developer {

    double pythonBonus;

    PythonDeveloper(String name, String id, double basicSalary,
                    double technicalAllowance, double pythonBonus) {

        super(name, id, basicSalary, technicalAllowance);
        this.pythonBonus = pythonBonus;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Python Developer");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Technical Allowance: " + (int)technicalAllowance);
        System.out.println("Python Bonus: " + (int)pythonBonus);
        System.out.println("Total Salary: " + (int)(calculateSalary() + pythonBonus));
    }
}

class Manager extends Employee {

    double managementAllowance;

    Manager(String name, String id, double basicSalary, double managementAllowance) {

        super(name, id, basicSalary);
        this.managementAllowance = managementAllowance;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Manager");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Management Allowance: " + (int)managementAllowance);
        System.out.println("Total Salary: " + (int)(getBasicSalary() + managementAllowance));
    }
}

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String role = sc.nextLine();

        if (role.equalsIgnoreCase("JavaDeveloper")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();
            sc.nextLine();
            String skill = sc.nextLine();
            double bonus = sc.nextDouble();

            JavaDeveloper jd = new JavaDeveloper(
                name, id, salary, allowance, skill, bonus
            );

            jd.displayDetails();
        }

        else if (role.equalsIgnoreCase("PythonDeveloper")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();
            double bonus = sc.nextDouble();

            PythonDeveloper pd = new PythonDeveloper(
                name, id, salary, allowance, bonus
            );

            pd.displayDetails();
        }

        else if (role.equalsIgnoreCase("Manager")) {

            String name = sc.nextLine();
            String id = sc.nextLine();
            double salary = sc.nextDouble();
            double allowance = sc.nextDouble();

            Manager m = new Manager(name, id, salary, allowance);

            m.displayDetails();
        }

        sc.close();
    }
}
