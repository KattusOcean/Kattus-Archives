package main.java.com.kattus.app.infrastructure.repository;

import java.sql.SQLException;

public interface BookDao {

    // Insert methods
    void insertBook(String isbn, String title, String author, String genre) throws SQLException;

    // Update methods
    void updateBookTitle(String newTitle, String isbn) throws SQLException;
    void updateBookAuthor(String newAuthor, String isbn) throws SQLException;
    void updateBookGenre(String newGenre, String isbn) throws SQLException;

    // Delete methods
    void deleteBook(String isbn) throws SQLException;

    // Search methods
    void searchBookByIsbn(String isbn) throws SQLException;
    void searchBookByTitle(String title) throws SQLException;
    void searchBookByAuthor(String author) throws SQLException;
    void searchBookByGenre(String genre) throws SQLException;
}
