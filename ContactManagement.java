
import java.util.ArrayList;
import java.util.Scanner;

public class ContactManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> contacts = new ArrayList<>();

        int n = sc.nextInt();
        sc.nextLine();

        // Add initial contacts
        for (int i = 0; i < n; i++) {
            contacts.add(sc.nextLine());
        }

        // Search contact
        String searchName = sc.nextLine();

        if (contacts.contains(searchName)) {
            System.out.println("Contact Found: " + searchName);
        } else {
            System.out.println("Contact Not Found: " + searchName);
        }

        // Update contact
        String oldName = sc.nextLine();
        String newName = sc.nextLine();

        int index = contacts.indexOf(oldName);

        if (index != -1) {
            contacts.set(index, newName);
            System.out.println("Contact Updated Successfully");
        }

        // Delete contact
        String deleteName = sc.nextLine();

        index = contacts.indexOf(deleteName);

        if (index != -1) {
            contacts.remove(index);
            System.out.println("Contact Deleted Successfully");
        }

        // Display final contacts
        System.out.println("Final Contacts: " + contacts);

        sc.close();
    }
}
