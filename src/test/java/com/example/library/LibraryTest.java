package com.example.library;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;

public class LibraryTest {
    @Test
    void addAndBorrowFlow() {
        Library lib = new Library(new LibraryPersistence(Path.of("data", "test_data.csv")));
        lib.delete("T1"); // cleanup if exists
        assertTrue(lib.addBook(new Book("T1", "Test Title", "Author")));
        assertFalse(lib.addBook(new Book("T1", "Dup", "X"))); // duplicate
        assertTrue(lib.borrow("T1"));
        assertFalse(lib.borrow("T1")); // already borrowed
        assertTrue(lib.returnBook("T1"));
        assertTrue(lib.delete("T1"));
    }
}
