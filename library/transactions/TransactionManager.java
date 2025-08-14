package library.transactions;

import library.books.Book;
import library.books.BookManager;
import library.users.User;

/**
 * Manages borrowing and returning books.
 */
public class TransactionManager {
    private BookManager bookManager;

    public TransactionManager(BookManager bookManager) {
        this.bookManager = bookManager;
    }

    /**
     * Handles the borrowing process for a user and a book.
     */
    public void borrowBook(User user, Book book) {
        Book foundBook = bookManager.findBookByIsbn(book.getIsbn());
        
        if (foundBook == null) {
            System.out.println("Transaction failed: The book '" + book.getTitle() + "' does not exist in the library.");
            return;
        }

        if (foundBook.isAvailable()) {
            foundBook.setAvailable(false);
            user.getBorrowedBooks().add(foundBook);
            System.out.println("Transaction successful: " + user.getName() + " has borrowed '" + foundBook.getTitle() + "'.");
        } else {
            System.out.println("Transaction failed: '" + foundBook.getTitle() + "' is currently on loan.");
        }
    }

    /**
     * Handles the returning process for a user and a book.
     */
    public void returnBook(User user, Book book) {
        Book foundBook = bookManager.findBookByIsbn(book.getIsbn());

        if (foundBook == null) {
            System.out.println("Transaction failed: The book '" + book.getTitle() + "' does not exist in the library.");
            return;
        }

        if (!foundBook.isAvailable()) {
            if (user.getBorrowedBooks().contains(foundBook)) {
                foundBook.setAvailable(true);
                user.getBorrowedBooks().remove(foundBook);
                System.out.println("Transaction successful: " + user.getName() + " has returned '" + foundBook.getTitle() + "'.");
            } else {
                System.out.println("Transaction failed: " + user.getName() + " did not borrow '" + foundBook.getTitle() + "'.");
            }
        } else {
            System.out.println("Transaction failed: '" + foundBook.getTitle() + "' is already available. Check for errors.");
        }
    }
}
