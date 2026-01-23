package main.java.com.kattus.app.infrastructure.repository;

import java.sql.SQLException;

public interface BookRepository {

    /** ===== INSERT METHODS ===== */
    void insert(String isbn, String title, String author, String genre) throws SQLException;

    /** ===== UPDATE METHODS ===== */
    void updateTitle(String newTitle, String isbn) throws SQLException;
    void updateAuthor(String newAuthor, String isbn) throws SQLException;
    void updateGenre(String newGenre, String isbn) throws SQLException;

    /** ===== DELETE METHODS ===== */
    void delete(String isbn) throws SQLException;

    /* ===== SEARCH METHODS ===== */
    void searchByIsbn(String isbn) throws SQLException;
    void searchByTitle(String title) throws SQLException;
    void searchByAuthor(String author) throws SQLException;
    void searchByGenre(String genre) throws SQLException;
    boolean existsByIsbn(String isbn) throws SQLException;
}
