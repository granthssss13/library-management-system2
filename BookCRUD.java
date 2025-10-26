import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 * NOTE: This is a standalone Java file to demonstrate the server-side
 * logic you requested. This code is NOT connected to the HTML dashboard.
 * * In a real application, this logic would be part of a Java Spring Boot
 * (or similar) application, exposed via a REST API, and would
 * connect to a real database (like PostgreSQL or MySQL).
 */

/**
 * Represents a Book entity (the "Model").
 * This is a simple Plain Old Java Object (POJO).
 */
class Book {
    private String isbn; // Often used as a unique ID
    private String title;
    private String author;
    private int year;
    private String status; // e.g., "Available", "Checked Out"

    // Constructor
    public Book(String isbn, String title, String author, int year, String status) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.status = status;
    }

    // Getters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getStatus() { return status; }

    // Setters (for updates)
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setYear(int year) { this.year = year; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year=" + year +
                ", status='" + status + '\'' +
                '}';
    }
}

/**
 * Manages the collection of books (the "Service" or "Repository" layer).
 * This class implements the CRUD operations.
 */
class LibraryService {
    // Using a List to simulate a database
    private List<Book> books = new ArrayList<>();

    // --- CREATE (C) ---
    /**
     * Adds a new book to the library.
     * @param book The book to add.
     * @return true if added, false if a book with the same ISBN already exists.
     */
    public boolean addBook(Book book) {
        if (getBookByIsbn(book.getIsbn()).isPresent()) {
            System.out.println("Error: Book with ISBN " + book.getIsbn() + " already exists.");
            return false;
        }
        books.add(book);
        System.out.println("Added: " + book.getTitle());
        return true;
    }

    // --- READ (R) ---
    /**
     * Retrieves all books from the library.
     * @return A list of all books.
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books); // Return a copy to prevent external modification
    }

    /**
     * Finds a book by its ISBN.
     * @param isbn The ISBN to search for.
     * @return An Optional containing the book if found, or an empty Optional.
     */
    public Optional<Book> getBookByIsbn(String isbn) {
        return books.stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst();
    }

    // --- UPDATE (U) ---
    /**
     * Updates an existing book's details.
     * @param isbn The ISBN of the book to update.
     * @param updatedBookData A Book object containing the new data.
     * @return true if updated, false if book was not found.
     */
    public boolean updateBook(String isbn, Book updatedBookData) {
        Optional<Book> existingBookOpt = getBookByIsbn(isbn);
        if (existingBookOpt.isPresent()) {
            Book existingBook = existingBookOpt.get();
            existingBook.setTitle(updatedBookData.getTitle());
            existingBook.setAuthor(updatedBookData.getAuthor());
            existingBook.setYear(updatedBookData.getYear());
            existingBook.setStatus(updatedBookData.getStatus());
            System.out.println("Updated: " + existingBook.getTitle());
            return true;
        }
        System.out.println("Error: Book with ISBN " + isbn + " not found.");
        return false;
    }

    // --- DELETE (D) ---
    /**
     * Deletes a book from the library by its ISBN.
     * @param isbn The ISBN of the book to delete.
     * @return true if deleted, false if book was not found.
     */
    public boolean deleteBook(String isbn) {
        boolean removed = books.removeIf(book -> book.getIsbn().equals(isbn));
        if (removed) {
            System.out.println("Deleted book with ISBN: " + isbn);
        } else {
            System.out.println("Error: Book with ISBN " + isbn + " not found for deletion.");
        }
        return removed;
    }
}

/**
 * Main class to demonstrate the CRUD operations.
 */
public class BookCRUD {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();

        System.out.println("--- 1. CREATING books ---");
        library.addBook(new Book("9780743273565", "The Great Gatsby", "F. Scott Fitzgerald", 1925, "Available"));
        library.addBook(new Book("9780451524935", "1984", "George Orwell", 1949, "Checked Out"));
        library.addBook(new Book("9780061120084", "To Kill a Mockingbird", "Harper Lee", 1960, "Available"));

        System.out.println("\n--- 2. READING all books ---");
        library.getAllBooks().forEach(System.out::println);

        System.out.println("\n--- 3. UPDATING a book ---");
        Book updatedData = new Book("9780451524935", "1984", "George Orwell", 1949, "Available"); // Status changed
        library.updateBook("9780451524935", updatedData);

        System.out.println("\n--- 4. READING one book (after update) ---");
        library.getBookByIsbn("9780451524935").ifPresent(System.out::println);

        System.out.println("\n--- 5. DELETING a book ---");
        library.deleteBook("9780743273565");

        System.out.println("\n--- 6. READING all books (after delete) ---");
        library.getAllBooks().forEach(System.out::println);
        
        System.out.println("\n--- 7. Testing edge case (delete non-existent) ---");
        library.deleteBook("123456789");
    }
}
