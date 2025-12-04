package Scenario1;
import java.util.*;

class Student {
    String name;
    int roll;
    int m1, m2, m3;
    int total;
    double percentage;
    char grade;

    void compute() {
        total = m1 + m2 + m3;
        percentage = total / 3.0;

        if (percentage >= 90) grade = 'A';
        else if (percentage >= 75) grade = 'B';
        else if (percentage >= 60) grade = 'C';
        else if (percentage >= 45) grade = 'D';
        else grade = 'F';
    }

    @Override
    public String toString() {
        return name + " | Roll: " + roll +
               " | Total: " + total +
               " | %: " + percentage +
               " | Grade: " + grade;
    }
}

public class StudentAnalyzer {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];

        readStudents(students);
        computeStats(students);
        printReport(students);
        findSummary(students);
        searchMenu(students);
    }

    static void readStudents(Student[] s) {
        for (int i = 0; i < s.length; i++) {
            s[i] = new Student();

            System.out.println("\nEnter details for student " + (i + 1));
            System.out.print("Name: ");
            s[i].name = sc.nextLine().trim();

            System.out.print("Roll Number: ");
            s[i].roll = sc.nextInt();

            s[i].m1 = validateMark("Subject 1 marks: ");
            s[i].m2 = validateMark("Subject 2 marks: ");
            s[i].m3 = validateMark("Subject 3 marks: ");

            sc.nextLine();
        }
    }

    static int validateMark(String msg) {
        int m = -1;
        while (true) {
            try {
                System.out.print(msg);
                m = sc.nextInt();
                if (m < 0 || m > 100)
                    System.out.println("Invalid! Enter 0–100.");
                else break;
            } catch (InputMismatchException e) {
                System.out.println("Enter numbers only!");
                sc.nextLine();
            }
        }
        return m;
    }

    static void computeStats(Student[] s) {
        for (Student st : s) st.compute();
    }

    static void printReport(Student[] s) {
        System.out.println("\n----- STUDENT REPORT -----");
        for (Student st : s) System.out.println(st);
    }

    static void findSummary(Student[] s) {
        Student topper = s[0];
        Student lowest = s[0];

        for (Student st : s) {
            if (st.total > topper.total) topper = st;
            if (st.total < lowest.total) lowest = st;
        }

        System.out.println("\nTopper: " + topper.name + " (" + topper.total + ")");
        System.out.println("Lowest Scorer: " + lowest.name + " (" + lowest.total + ")");
    }

    static void searchMenu(Student[] s) {
        System.out.print("\nSearch student by name: ");
        String q = sc.nextLine().toLowerCase();

        System.out.println("\nSearch Results:");
        for (Student st : s)
            if (st.name.toLowerCase().contains(q))
                System.out.println(st);
    }
}
