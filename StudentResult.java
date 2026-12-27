
import java.util.Scanner;

class Student {

    private int rollNumber;
    private String studentName;
    private int marks;

    Student(int rollNumber, String studentName, int marks) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        setMarks(marks);
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            this.marks = 0;
        }
    }

    public int getMarks() {
        return marks;
    }

    String calculateGrade() {

        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else {
            return "Fail";
        }
    }

    void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }
}

public class StudentResult {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int roll = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();

        int marks = sc.nextInt();

        Student student = new Student(roll, name, marks);

        student.display();
    }
}
