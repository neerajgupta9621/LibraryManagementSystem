import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int bookId;
    String bookName;
    String authorName;
    boolean isIssued;

    Book(int id, String name, String author) {
        this.bookId = id;
        this.bookName = name;
        this.authorName = author;
        this.isIssued = false;
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + authorName);
        System.out.println("Status: " + (isIssued ? "Issued" : "Available"));
        System.out.println("----------------------------------");
    }
}

public class LibraryManagementSystem {
    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n==== Library Management System ====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    issueBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    System.out.println("Thank you for using Library System!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);
    }

    // Book add karne ka method
    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // buffer clear
        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, name, author));
        System.out.println("Book added successfully!");
    }

    // Sab books dekhne ka method
    static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available!");
        } else {
            System.out.println("\n---- Book List ----");
            for (Book b : books) {
                b.displayBook();
            }
        }
    }

    // Search book by name
    static void searchBook() {
        sc.nextLine();
        System.out.print("Enter Book Name to search: ");
        String search = sc.nextLine().toLowerCase();
        boolean found = false;

        for (Book b : books) {
            if (b.bookName.toLowerCase().contains(search)) {
                b.displayBook();
                found = true;
            }
        }

        if (!found)
            System.out.println("No book found with this name.");
    }

    // Issue book
    static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();
        boolean found = false;

        for (Book b : books) {
            if (b.bookId == id) {
                found = true;
                if (!b.isIssued) {
                    b.isIssued = true;
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book already issued!");
                }
                break;
            }
        }

        if (!found)
            System.out.println("Book not found!");
    }

    // Return book
    static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        boolean found = false;

        for (Book b : books) {
            if (b.bookId == id) {
                found = true;
                if (b.isIssued) {
                    b.isIssued = false;
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not issued.");
                }
                break;
            }
        }

        if (!found)
            System.out.println("Book not found!");
    }
}
