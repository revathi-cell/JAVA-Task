
import java.util.ArrayList;
import java.util.Scanner;

public class StudentAttendance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> students = new ArrayList<>();

        int n = sc.nextInt();

        // Add initial student roll numbers
        for (int i = 0; i < n; i++) {
            students.add(sc.nextInt());
        }

        // Add a new student
        int newRoll = sc.nextInt();
        students.add(newRoll);

        System.out.println("Student Added: " + newRoll);

        // Remove an absent student
        int removeRoll = sc.nextInt();

        if (students.contains(removeRoll)) {
            students.remove(Integer.valueOf(removeRoll));
            System.out.println("Student Removed: " + removeRoll);
        }

        // Search for a student
        int searchRoll = sc.nextInt();

        if (students.contains(searchRoll)) {
            System.out.println("Student " + searchRoll + " is Present");
        } else {
            System.out.println("Student " + searchRoll + " is Absent");
        }

        // Display final attendance
        System.out.println("Final Attendance: " + students);

        sc.close();
    }
}
