package library;

import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter User Name: ");
        String name = sc.nextLine();
        User user = new User(userId, name);

        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. View Available Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Borrowed Books");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    library.displayAvailableBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    Book bookToIssue = library.findBookById(issueId);
                    if (bookToIssue != null && library.issueBook(bookToIssue, user)) {
                        System.out.println("Book issued successfully.");
                    } else {
                        System.out.println("Book not available or already issued.");
                    }
                    break;
                case 3:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    Book bookToReturn = library.findBookById(returnId);
                    if (bookToReturn != null && library.returnBook(bookToReturn, user)) {
                        System.out.println("Book returned successfully.");
                    } else {
                        System.out.println("You haven't borrowed this book.");
                    }
                    break;
                case 4:
                    System.out.println("Your Borrowed Books:");
                    for (Book b : user.getBorrowedBooks()) {
                        System.out.println(b);
                    }
                    break;
                case 5:
                    exit = true;
                    System.out.println("Thank you for using the Library System.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}