package model;

import java.util.ArrayList;
import java.util.List;

public class LibraryMember {
    private String name;
    private String memberId;
    private List<Book> borrowedBooks;
    private List<Book> reservedBooks; // New field

    public LibraryMember(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = new ArrayList<>();
        this.reservedBooks = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getMemberId() { return memberId; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }
    public List<Book> getReservedBooks() { return reservedBooks; }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        book.borrowBook();
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
        book.returnBook();
    }

    public void addReservedBook(Book book) { reservedBooks.add(book); }
    public void removeReservedBook(Book book) { reservedBooks.remove(book); }
    public boolean hasReservedBook(Book book) { return reservedBooks.contains(book); }

    @Override
    public String toString() {
        return "LibraryMember [Name=" + name + ", MemberID=" + memberId +
                ", BorrowedBooks=" + borrowedBooks.size() +
                ", ReservedBooks=" + reservedBooks.size() + "]";
    }
}
