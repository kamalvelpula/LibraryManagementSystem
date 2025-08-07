package library;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
        books.add(new Book(1, "Java Basics"));
        books.add(new Book(2, "OOP in Java"));
        books.add(new Book(3, "Spring Framework"));
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void displayAvailableBooks() {
        System.out.println("Available Books:");
        for (Book book : books) {
            if (!book.isIssued()) {
                System.out.println(book);
            }
        }
    }

    public Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public boolean issueBook(Book book, User user) {
        if (!book.isIssued()) {
            book.setIssued(true);
            user.borrowBook(book);
            return true;
        }
        return false;
    }

    public boolean returnBook(Book book, User user) {
        if (book.isIssued() && user.getBorrowedBooks().contains(book)) {
            book.setIssued(false);
            user.returnBook(book);
            return true;
        }
        return false;
    }
}