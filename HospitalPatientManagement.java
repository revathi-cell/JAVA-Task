
import java.util.ArrayList;
import java.util.Scanner;

class Patient {

    private int patientId;
    private String patientName;
    private int age;

    Patient(int patientId, String patientName, int age) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void display() {
        System.out.println(patientId + " " + patientName + " " + age);
    }
}

public class HospitalPatientManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Patient> patients = new ArrayList<>();

        int n = sc.nextInt();

        // Add patients
        for (int i = 0; i < n; i++) {

            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();

            Patient p = new Patient(id, name, age);
            patients.add(p);
        }

        // Search patient
        int searchId = sc.nextInt();

        boolean found = false;

        for (Patient p : patients) {

            if (p.getPatientId() == searchId) {
                System.out.print("Patient Found: ");
                p.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found: " + searchId);
        }

        // Update patient age
        int updateId = sc.nextInt();
        int newAge = sc.nextInt();

        found = false;

        for (Patient p : patients) {

            if (p.getPatientId() == updateId) {
                p.setAge(newAge);
                System.out.println("Patient Age Updated Successfully");
                found = true;
                break;
            }
        }

        // Remove patient
        int removeId = sc.nextInt();

        for (int i = 0; i < patients.size(); i++) {

            if (patients.get(i).getPatientId() == removeId) {
                patients.remove(i);
                System.out.println("Patient Removed Successfully");
                break;
            }
        }

        // Display remaining patients
        System.out.println("Final Patient List:");

        for (Patient p : patients) {
            p.display();
        }

        sc.close();
    }
}
