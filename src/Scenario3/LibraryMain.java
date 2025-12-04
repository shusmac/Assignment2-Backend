package Scenario3;
import java.util.*;

public class LibraryMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n----- LIBRARY MENU -----");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int c = sc.nextInt();
            sc.nextLine();

            switch (c) {
                case 1 -> {
                    System.out.print("ISBN: ");
                    String i = sc.nextLine();
                    System.out.print("Title: ");
                    String t = sc.nextLine();
                    System.out.print("Author: ");
                    String a = sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Copies: ");
                    int cp = sc.nextInt();
                    System.out.print("Year: ");
                    int y = sc.nextInt();
                    sc.nextLine();

                    lib.addBook(new Book(i, t, a, cat, cp, y));
                }
                case 2 -> {
                    System.out.print("Member ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    lib.registerMember(new Member(id, name, email, phone));
                }
                case 3 -> {
                    System.out.print("Search title: ");
                    lib.searchByTitle(sc.nextLine());
                }
                case 4 -> {
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Member ID: ");
                    lib.issueBook(isbn, sc.nextInt());
                }
                case 5 -> {
                    System.out.print("Issue ID: ");
                    lib.returnBook(sc.nextInt());
                }
                case 6 -> System.exit(0);
            }
        }
    }
}
