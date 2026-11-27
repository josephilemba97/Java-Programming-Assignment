import java.util.Scanner;
import java.util.Vector;
import java.util.Enumeration;

public class ConsoleSearch {

    public static void search(Vector<Student> students) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name to search: ");
        String searchName = input.nextLine();

        Enumeration<Student> records = students.elements();
        boolean found = false;

        while (records.hasMoreElements()) {
            Student s = records.nextElement();

            if (s.getName().equalsIgnoreCase(searchName)) {
                System.out.println("\nStudent found:");
                System.out.println(s);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }
}