package library.books;

import java.util.HashMap;
import java.util.Map;

public class BookManager {
    private Map<String, Book> books;

    public BookManager() {
        this.books = new HashMap<>();
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            System.out.println("Error: A book with ISBN " + book.getIsbn() + " already exists.");
        } else {
            books.put(book.getIsbn(), book);
            System.out.println("Book added: " + book);
        }
    }

  
    public Book findBookByIsbn(String isbn) {
        return books.get(isbn);
    }

    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The library has no books yet.");
            return;
        }

        System.out.println("Current Book Collection:");
        for (Book book : books.values()) {
            String status = book.isAvailable() ? "Available" : "On Loan";
            System.out.println("- " + book.toString() + " [" + status + "]");
        }
    }
}