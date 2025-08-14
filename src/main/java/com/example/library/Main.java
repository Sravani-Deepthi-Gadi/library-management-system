package com.example.library;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Path dataPath = Path.of("data", "library_data.csv");
        LibraryPersistence persistence = new LibraryPersistence(dataPath);
        Library library = new Library(persistence);

        seedDataIfEmpty(library);

        System.out.println("==== Library Management System ====");
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addBookFlow(library);
                case "2" -> listBooksFlow(library);
                case "3" -> searchFlow(library);
                case "4" -> borrowFlow(library);
                case "5" -> returnFlow(library);
                case "6" -> deleteFlow(library);
                case "0" -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1) Add Book");
        System.out.println("2) View All Books");
        System.out.println("3) Search by Title");
        System.out.println("4) Borrow a Book");
        System.out.println("5) Return a Book");
        System.out.println("6) Delete a Book");
        System.out.println("0) Exit");
        System.out.print("Select an option: ");
    }

    private static void addBookFlow(Library library) {
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();

        if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        boolean ok = library.addBook(new Book(id, title, author));
        System.out.println(ok ? "Book added." : "Book ID already exists.");
    }

    private static void listBooksFlow(Library library) {
        List<Book> books = library.listBooks();
        if (books.isEmpty()) {
            System.out.println("(no books found)");
            return;
        }
        System.out.println("--- Books ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private static void searchFlow(Library library) {
        System.out.print("Enter title keyword: ");
        String kw = scanner.nextLine().trim();
        List<Book> result = library.searchByTitle(kw);
        if (result.isEmpty()) {
            System.out.println("No books matched.");
        } else {
            for (Book b : result) System.out.println(b);
        }
    }

    private static void borrowFlow(Library library) {
        System.out.print("Enter Book ID to borrow: ");
        String id = scanner.nextLine().trim();
        System.out.println(library.borrow(id) ? "Borrowed successfully." : "Cannot borrow (not found or unavailable).");
    }

    private static void returnFlow(Library library) {
        System.out.print("Enter Book ID to return: ");
        String id = scanner.nextLine().trim();
        System.out.println(library.returnBook(id) ? "Returned successfully." : "Cannot return (not found or already available).");
    }

    private static void deleteFlow(Library library) {
        System.out.print("Enter Book ID to delete: ");
        String id = scanner.nextLine().trim();
        System.out.println(library.delete(id) ? "Deleted." : "Book not found.");
    }

    private static void seedDataIfEmpty(Library library) {
        if (library.listBooks().isEmpty()) {
            library.addBook(new Book("B1001", "Clean Code", "Robert C. Martin"));
            library.addBook(new Book("B1002", "Effective Java", "Joshua Bloch"));
            library.addBook(new Book("B1003", "Introduction to Algorithms", "Cormen, Leiserson, Rivest, Stein"));
        }
    }
}
