import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean issued;
    String issuedTo;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
        this.issuedTo = "";
    }
}

public class LibraryManagement {

    static ArrayList<Book> books = new ArrayList<Book>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;

        while (choice != 7) {
            System.out.println();
            System.out.println(" LIBRARY MANAGEMENT SYSTEM ");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                addBook();
            } else if (choice == 2) {
                viewBooks();
            } else if (choice == 3) {
                searchBook();
            } else if (choice == 4) {
                issueBook();
            } else if (choice == 5) {
                returnBook();
            } else if (choice == 6) {
                deleteBook();
            } else if (choice == 7) {
                System.out.println("Thank you for using the library system.");
            } else {
                System.out.println("Wrong choice, try again.");
            }
        }
    }

    static void addBook() {
        System.out.print("Enter book id: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).id == id) {
                System.out.println("A book with this id already exists.");
                return;
            }
        }

        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter author name: ");
        String author = sc.nextLine();

        Book b = new Book(id, title, author);
        books.add(b);
        System.out.println("Book added successfully.");
    }

    static void viewBooks() {
        if (books.size() == 0) {
            System.out.println("No books in the library.");
            return;
        }

        System.out.println();
        System.out.println("ID\tTitle\t\tAuthor\t\tStatus");
        
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            String status;
            if (b.issued) {
                status = "Issued to " + b.issuedTo;
            } else {
                status = "Available";
            }
            System.out.println(b.id + "\t" + b.title + "\t\t" + b.author + "\t\t" + status);
        }
    }

    static void searchBook() {
        System.out.print("Enter title to search: ");
        String name = sc.nextLine();
        boolean found = false;

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.title.toLowerCase().contains(name.toLowerCase())) {
                System.out.println("Found: " + b.id + " - " + b.title + " by " + b.author);
                if (b.issued) {
                    System.out.println("Status: Issued to " + b.issuedTo);
                } else {
                    System.out.println("Status: Available");
                }
                found = true;
            }
        }

        if (found == false) {
            System.out.println("No book found with that title.");
        }
    }

    static void issueBook() {
        System.out.print("Enter book id to issue: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.id == id) {
                if (b.issued) {
                    System.out.println("Sorry, this book is already issued.");
                } else {
                    System.out.print("Enter student name: ");
                    String student = sc.nextLine();
                    b.issued = true;
                    b.issuedTo = student;
                    System.out.println("Book issued to " + student);
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    static void returnBook() {
        System.out.print("Enter book id to return: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.id == id) {
                if (b.issued) {
                    b.issued = false;
                    b.issuedTo = "";
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("This book was not issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    static void deleteBook() {
        System.out.print("Enter book id to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).id == id) {
                books.remove(i);
                System.out.println("Book deleted.");
                return;
            }
        }
        System.out.println("Book not found.");
    }
}