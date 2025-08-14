package com.example.library;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LibraryPersistence {
    private final Path dataFile;

    public LibraryPersistence(Path dataFile) {
        this.dataFile = dataFile;
    }

    public List<Book> load() {
        List<Book> books = new ArrayList<>();
        if (!Files.exists(dataFile)) return books;
        try (BufferedReader reader = Files.newBufferedReader(dataFile, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                books.add(Book.fromCsv(line));
            }
        } catch (IOException e) {
            System.err.println("Failed to load data: " + e.getMessage());
        }
        return books;
    }

    public void save(List<Book> books) {
        try {
            Files.createDirectories(dataFile.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(dataFile, StandardCharsets.UTF_8)) {
                writer.write("# id,title,author,available");
                writer.newLine();
                for (Book b : books) {
                    writer.write(b.toCsv());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to save data: " + e.getMessage());
        }
    }
}
