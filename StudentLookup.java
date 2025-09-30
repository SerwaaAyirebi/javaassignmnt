import java.util.HashMap;
import java.util.Scanner;

public class StudentLookup {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "Serwaa Ayirebi");
        students.put(102, "Kwame Mensah");
        students.put(103, "Abena Osei");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your Student ID: ");
        int id = scanner.nextInt();

        if (students.containsKey(id)) {
            System.out.println("Welcome, " + students.get(id));
        } else {
            System.out.println("Student not found!");
        }

        scanner.close();
    }
}
