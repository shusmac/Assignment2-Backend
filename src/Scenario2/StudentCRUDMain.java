package Scenario2;
import java.util.*;

public class StudentCRUDMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n--- STUDENT RECORD MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> manager.addStudent();
                case 2 -> manager.displayStudents();
                case 3 -> {
                    System.out.print("Enter roll to search: ");
                    Student s = manager.searchStudent(sc.nextInt());
                    if (s != null) s.display();
                    else System.out.println("Not found!");
                }
                case 4 -> manager.updateStudent();
                case 5 -> manager.deleteStudent();
                case 6 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
