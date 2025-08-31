import model.Book;
import model.LibraryMember;
import system.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("1984", "George Orwell", "ISBN001");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "ISBN002");
        library.addBook(book1);
        library.addBook(book2);

        LibraryMember member1 = new LibraryMember("Alice", "M001");
        LibraryMember member2 = new LibraryMember("Bob", "M002");
        library.addMember(member1);
        library.addMember(member2);

        library.borrowBook("M001", "ISBN001");
        library.borrowBook("M002", "ISBN001");
        library.returnBook("M001", "ISBN001");
        library.borrowBook("M002", "ISBN001");
    }
}
