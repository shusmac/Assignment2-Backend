package Scenario3;
import java.io.Serializable;

class Book implements Serializable {
    private String isbn, title, author, category;
    private int totalCopies, availableCopies, year;

    public Book(String isbn, String title, String author, String category, int totalCopies, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.year = year;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public int getAvailableCopies() { return availableCopies; }

    public void issue() { availableCopies--; }
    public void returned() { availableCopies++; }

    @Override
    public String toString() {
        return title + " | " + isbn + " | Available: " +
               availableCopies + "/" + totalCopies;
    }
}
