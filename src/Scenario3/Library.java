package Scenario3;
import java.util.*;

class Library {
    Map<String, Book> books = new HashMap<>();
    Map<Integer, Member> members = new HashMap<>();
    List<IssueRecord> issues = new ArrayList<>();

    public void addBook(Book b) {
        books.put(b.getIsbn(), b);
        System.out.println("Book added.");
    }

    public void searchByTitle(String title) {
        title = title.toLowerCase();
        for (Book b : books.values())
            if (b.getTitle().toLowerCase().contains(title))
                System.out.println(b);
    }

    public void registerMember(Member m) {
        members.put(m.memberId, m);
        System.out.println("Member Registered.");
    }

    public void issueBook(String isbn, int memberId) {
        Book b = books.get(isbn);
        Member m = members.get(memberId);

        if (b == null || m == null) {
            System.out.println("Invalid details!");
            return;
        }
        if (b.getAvailableCopies() == 0) {
            System.out.println("Book not available!");
            return;
        }

        b.issue();
        IssueRecord ir = new IssueRecord(issues.size() + 1, isbn, memberId);
        issues.add(ir);
        m.history.add(ir);

        System.out.println("Book Issued!");
    }

    public void returnBook(int issueId) {
        for (IssueRecord ir : issues) {
            if (ir.id == issueId && !ir.isReturned()) {
                ir.returnBook();
                books.get(ir.isbn).returned();
                System.out.println("Book Returned. Fine: " + ir.fine);
                return;
            }
        }
        System.out.println("Issue ID not found!");
    }
}
