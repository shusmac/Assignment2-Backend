package Scenario3;
import java.io.Serializable;
import java.time.LocalDate;

class IssueRecord implements Serializable {
    int id;
    String isbn;
    int memberId;
    LocalDate issueDate, dueDate, returnDate;
    double fine;

    public IssueRecord(int id, String isbn, int memberId) {
        this.id = id;
        this.isbn = isbn;
        this.memberId = memberId;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(14);
    }

    void returnBook() {
        returnDate = LocalDate.now();
        if (returnDate.isAfter(dueDate)) {
            long daysLate = returnDate.toEpochDay() - dueDate.toEpochDay();
            fine = daysLate * 5; 
        }
    }

    boolean isReturned() {
        return returnDate != null;
    }
}
