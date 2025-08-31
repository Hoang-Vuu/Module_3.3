package model;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isBorrowed;
    private boolean reserved; // New field

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isBorrowed = false;
        this.reserved = false;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public boolean isBorrowed() { return isBorrowed; }
    public boolean isReserved() { return reserved; }

    public void borrowBook() { isBorrowed = true; }
    public void returnBook() { isBorrowed = false; }
    public void setReserved(boolean reserved) { this.reserved = reserved; }

    @Override
    public String toString() {
        return "Book [Title=" + title + ", Author=" + author + ", ISBN=" + isbn +
                ", Borrowed=" + isBorrowed + ", Reserved=" + reserved + "]";
    }
}
