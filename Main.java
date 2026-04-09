import java.util.*;

class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}

class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(int bookId, String title, String author, boolean isAvailable) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    public int getBookId() {
        return bookId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean status) {
        this.isAvailable = status;
    }

    public String toString() {
        return "ID: " + bookId + ", Title: " + title + ", Author: " + author + ", Available: " + isAvailable;
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public Library() {
        books.add(new Book(1, "Java Basics", "James", true));
        books.add(new Book(2, "OOP Concepts", "Martin", true));
        books.add(new Book(3, "Data Structures", "Mark", true));
        books.add(new Book(4, "Algorithms", "CLRS", true));
        books.add(new Book(5, "Database Systems", "Elmasri", true));
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void issueBook(int id) throws LibraryException {
        for (Book b : books) {
            if (b.getBookId() == id) {
                if (!b.isAvailable()) {
                    throw new LibraryException("Book already issued!");
                }
                b.setAvailable(false);
                System.out.println("Book issued successfully!");
                return;
            }
        }
        throw new LibraryException("Book not found!");
    }

    public void returnBook(int id) throws LibraryException {
        for (Book b : books) {
            if (b.getBookId() == id) {
                if (b.isAvailable()) {
                    throw new LibraryException("Invalid return! Book was not issued.");
                }
                b.setAvailable(true);
                System.out.println("Book returned successfully!");
                return;
            }
        }
        throw new LibraryException("Book not found!");
    }

    public void displayAvailableBooks() {
        for (Book b : books) {
            if (b.isAvailable()) {
                System.out.println(b);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book\n2. Issue Book\n3. Return Book\n4. Display Available Books\n5. Exit");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        lib.addBook(new Book(id, title, author, true));
                        break;

                    case 2:
                        System.out.print("Enter Book ID: ");
                        lib.issueBook(sc.nextInt());
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        lib.returnBook(sc.nextInt());
                        break;

                    case 4:
                        lib.displayAvailableBooks();
                        break;

                    case 5:
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}