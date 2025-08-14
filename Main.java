import library.books.Book;
import library.books.BookManager;
import library.transactions.TransactionManager;
import library.users.Librarian;
import library.users.Student;

public class Main {
    public static void main(String[] args) {
        // Create instances of our managers and a transaction manager
        BookManager bookManager = new BookManager();
        TransactionManager transactionManager = new TransactionManager(bookManager);
        System.out.println("--- Initializing the Library Management System ---");

        // 1. Add some books
        System.out.println("\n[Step 1] Adding books...");
        Book book1 = new Book("The Lord of the Rings", "J.R.R. Tolkien", "978-0618053267");
        Book book2 = new Book("The Hobbit", "J.R.R. Tolkien", "978-0345339683");
        Book book3 = new Book("Pride and Prejudice", "Jane Austen", "978-0141439518");

        bookManager.addBook(book1);
        bookManager.addBook(book2);
        bookManager.addBook(book3);

        // 2. Add some users
        System.out.println("\n[Step 2] Adding users...");
        Librarian librarian = new Librarian("Alice", 101, "Admin");
        Student student1 = new Student("Bob", 201, "Computer Science");
        Student student2 = new Student("Charlie", 202, "Literature");

        // 3. Display initial status
        System.out.println("\n[Step 3] Library Status:");
        bookManager.listAllBooks();
        System.out.println("\nUsers in the system:");
        System.out.println("- " + librarian.getName() + " (Librarian)");
        System.out.println("- " + student1.getName() + " (Student)");
        System.out.println("- " + student2.getName() + " (Student)");

        // 4. Demonstrate borrowing a book
        System.out.println("\n[Step 4] Bob tries to borrow 'The Hobbit'...");
        transactionManager.borrowBook(student1, book2);

        // 5. Demonstrate borrowing a book that is already borrowed
        System.out.println("\n[Step 5] Charlie tries to borrow the same book...");
        transactionManager.borrowBook(student2, book2);

        // 6. Demonstrate borrowing a book that doesn't exist
        System.out.println("\n[Step 6] Bob tries to borrow a non-existent book...");
        Book nonExistentBook = new Book("Non-existent Book", "Author", "12345");
        transactionManager.borrowBook(student1, nonExistentBook);

        // 7. Display updated status
        System.out.println("\n[Step 7] Updated Library Status:");
        bookManager.listAllBooks();

        // 8. Demonstrate returning a book
        System.out.println("\n[Step 8] Bob returns 'The Hobbit'...");
        transactionManager.returnBook(student1, book2);

        // 9. Final status check
        System.out.println("\n[Step 9] Final Library Status:");
        bookManager.listAllBooks();
    }
}