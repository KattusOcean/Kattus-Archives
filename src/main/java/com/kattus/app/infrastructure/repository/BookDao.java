package main.java.com.kattus.app.infrastructure.repository;

import main.java.com.kattus.app.domain.entities.Book;

import java.sql.SQLException;

public interface BookDao {

    /** ===== INSERT METHODS ===== */
    void insertBook(String isbn, String title, String author, String genre) throws SQLException;

    /** ===== UPDATE METHODS ===== */
    void updateBookTitle(String newTitle, String isbn) throws SQLException;
    void updateBookAuthor(String newAuthor, String isbn) throws SQLException;
    void updateBookGenre(String newGenre, String isbn) throws SQLException;

    /** ===== DELETE METHODS ===== */
    void deleteBook(String isbn) throws SQLException;

    /* ===== SEARCH METHODS ===== */
    void searchBookByIsbn(String isbn) throws SQLException;
    void searchBookByTitle(String title) throws SQLException;
    void searchBookByAuthor(String author) throws SQLException;
    void searchBookByGenre(String genre) throws SQLException;
}
