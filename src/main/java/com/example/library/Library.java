package com.example.library;

import java.util.*;

public class Library {
    private final Map<String, Book> byId = new HashMap<>();
    private final LibraryPersistence persistence;

    public Library(LibraryPersistence persistence) {
        this.persistence = persistence;
        for (Book b : persistence.load()) {
            byId.put(b.getId(), b);
        }
    }

    public boolean addBook(Book book) {
        if (byId.containsKey(book.getId())) return false;
        byId.put(book.getId(), book);
        persist();
        return true;
    }

    public List<Book> listBooks() {
        return new ArrayList<>(byId.values());
    }

    public Book findById(String id) {
        return byId.get(id);
    }

    public List<Book> searchByTitle(String keyword) {
        String key = keyword.toLowerCase();
        List<Book> result = new ArrayList<>();
        for (Book b : byId.values()) {
            if (b.getTitle().toLowerCase().contains(key)) {
                result.add(b);
            }
        }
        return result;
    }

    public boolean borrow(String id) {
        Book b = byId.get(id);
        if (b == null || !b.isAvailable()) return false;
        b.setAvailable(false);
        persist();
        return true;
    }

    public boolean returnBook(String id) {
        Book b = byId.get(id);
        if (b == null || b.isAvailable()) return false;
        b.setAvailable(true);
        persist();
        return true;
    }

    public boolean delete(String id) {
        Book removed = byId.remove(id);
        if (removed != null) {
            persist();
            return true;
        }
        return false;
    }

    private void persist() {
        persistence.save(listBooks());
    }
}
