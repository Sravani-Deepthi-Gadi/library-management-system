package com.example.library;

import java.util.Objects;

public class Book {
    private String id;
    private String title;
    private String author;
    private boolean available;

    public Book(String id, String title, String author) {
        this.id = id.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.available = true;
    }

    public Book(String id, String title, String author, boolean available) {
        this.id = id.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.available = available;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("Book{id='%s', title='%s', author='%s', available=%s}",
                id, title, author, available ? "Yes" : "No");
    }

    public String toCsv() {
        // Escape commas by replacing with \, for simplicity
        String safeTitle = title.replace(",", "\\,");
        String safeAuthor = author.replace(",", "\\,");
        return id + "," + safeTitle + "," + safeAuthor + "," + available;
    }

    public static Book fromCsv(String line) {
        // Simple CSV parsing handling escaped commas
        // Split into 4 parts: id, title, author, available
        StringBuilder field = new StringBuilder();
        String[] fields = new String[4];
        int idx = 0;
        boolean escaped = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (escaped) {
                field.append(c);
                escaped = false;
            } else if (c == '\\') {
                escaped = true;
            } else if (c == ',' && idx < 3) {
                fields[idx++] = field.toString();
                field.setLength(0);
            } else {
                field.append(c);
            }
        }
        fields[idx] = field.toString();
        String id = fields[0];
        String title = fields[1];
        String author = fields[2];
        boolean available = Boolean.parseBoolean(fields[3]);
        return new Book(id, title, author, available);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
