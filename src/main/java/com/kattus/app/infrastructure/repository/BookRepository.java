package main.java.com.kattus.app.infrastructure.repository;

public interface BookRepository {

    /** ===== INSERT METHODS ===== */
    void insert(String isbn, String title, String author, String genre);

    /** ===== UPDATE METHODS ===== */
    void updateTitle(String newTitle, String isbn);
    void updateAuthor(String newAuthor, String isbn);
    void updateGenre(String newGenre, String isbn);

    /** ===== DELETE METHODS ===== */
    void delete(String isbn);

    /* ===== SEARCH METHODS ===== */
    void searchByIsbn(String isbn);
    void searchByTitle(String title);
    void searchByAuthor(String author);
    void searchByGenre(String genre);

    /* ===== CHECK METHODS ===== */
    boolean existsByIsbn(String isbn);
}
