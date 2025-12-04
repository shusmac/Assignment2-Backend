package Scenario2;
import java.util.*;

class StudentManager {
    ArrayList<Student> list = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Roll: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Course: ");
        String course = sc.nextLine();

        int[] marks = new int[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Mark " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
        sc.nextLine();

        list.add(new Student(name, roll, course, marks));
        System.out.println("Student Added!");
    }

    public void displayStudents() {
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : list) s.display();
    }

    public Student searchStudent(int roll) {
        for (Student s : list)
            if (s.getRoll() == roll) return s;
        return null;
    }

    public void updateStudent() {
        System.out.print("Enter roll to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        Student s = searchStudent(roll);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("New Name: ");
        s.setName(sc.nextLine());

        System.out.print("New Course: ");
        s.setCourse(sc.nextLine());

        System.out.println("Updated Successfully!");
    }

    public void deleteStudent() {
        System.out.print("Enter roll to delete: ");
        int roll = sc.nextInt();
        sc.nextLine();

        Student s = searchStudent(roll);
        if (s != null) {
            list.remove(s);
            System.out.println("Deleted!");
        } else {
            System.out.println("Student not found!");
        }
    }
}
