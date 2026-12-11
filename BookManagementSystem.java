package lab;


import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class BookNotFoundException extends Exception {
    public BookNotFoundException(String message) {
        super(message);
    }
}

class DuplicateBookException extends Exception {
    public DuplicateBookException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

class Book {
    int bookId;
    String bookName;
    String author;
    String genre;
    double bookPrice;

    Book(int bookId, String bookName,
         String author, String genre,
         double bookPrice) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.genre = genre;
        this.bookPrice = bookPrice;
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Genre: " + genre);
        System.out.println("Book Price: " + bookPrice);
        System.out.println("------------------------");
    }
}

public class BookManagementSystem {

    static HashMap<Integer, Book> books =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Book
    static void addBook() throws DuplicateBookException, InvalidPriceException {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (books.containsKey(id)) {
            throw new DuplicateBookException(
                    "Book ID already exists!");
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        System.out.print("Enter Genre: ");
        String genre = sc.nextLine();

        System.out.print("Enter Book Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Book price must be greater than zero!");
        }

        Book b = new Book(id, name, author,
                          genre, price);

        books.put(id, b);

        System.out.println("Book added successfully!");
    }

    // Display All Books
    static void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        for (Map.Entry<Integer, Book> entry :
                books.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Book
    static void searchBook() throws BookNotFoundException {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        if (!books.containsKey(id)) {
            throw new BookNotFoundException(
                    "Book not found!");
        }

        books.get(id).display();
    }

    // Update Book
    static void updateBook() throws BookNotFoundException, InvalidPriceException {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!books.containsKey(id)) {
            throw new BookNotFoundException(
                    "Book not found!");
        }

        Book b = books.get(id);

        System.out.print("Enter New Book Name: ");
        b.bookName = sc.nextLine();

        System.out.print("Enter New Author: ");
        b.author = sc.nextLine();

        System.out.print("Enter New Genre: ");
        b.genre = sc.nextLine();

        System.out.print("Enter New Book Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Invalid book price!");
        }

        b.bookPrice = price;

        System.out.println("Book updated successfully!");
    }

    // Delete Book
    static void deleteBook() throws BookNotFoundException {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        if (!books.containsKey(id)) {
            throw new BookNotFoundException(
                    "Book not found!");
        }

        books.remove(id);

        System.out.println("Book deleted successfully!");
    }

    // Search by Genre
    static void searchByGenre() {

        sc.nextLine();

        System.out.print("Enter Genre: ");
        String genre = sc.nextLine();

        boolean found = false;

        for (Book b : books.values()) {

            if (b.genre.equalsIgnoreCase(genre)) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found in this genre!");
        }
    }

    public static void main(String[] args) {

        int choice = 0;

        do {
            try {
                System.out.println("\n===== BOOK MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book");
                System.out.println("4. Update Book");
                System.out.println("5. Delete Book");
                System.out.println("6. Search By Genre");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addBook();
                        break;

                    case 2:
                        displayBooks();
                        break;

                    case 3:
                        searchBook();
                        break;

                    case 4:
                        updateBook();
                        break;

                    case 5:
                        deleteBook();
                        break;

                    case 6:
                        searchByGenre();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (BookNotFoundException |
                     DuplicateBookException |
                     InvalidPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}