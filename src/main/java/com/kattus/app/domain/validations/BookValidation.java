package main.java.com.kattus.app.domain.validations;

import main.java.com.kattus.app.domain.entities.Book;

public class BookValidation {
    public void validate (Book book) {
        if (book.getIsbn() == null || book.getIsbn().isBlank()) {
            throw new IllegalArgumentException("ISBN required");
        } else if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title required");
        } else if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new IllegalArgumentException("Author required");
        } else if (book.getGenre() == null || book.getGenre().isBlank()) {
            throw new IllegalArgumentException("Genre required");
        }
    }
}
