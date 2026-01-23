package main.java.com.kattus.app.application.service;

import main.java.com.kattus.app.application.port.BookDTO;
import main.java.com.kattus.app.domain.exceptions.BookDoesNotExistException;
import main.java.com.kattus.app.domain.exceptions.BookExistsException;
import main.java.com.kattus.app.domain.validations.BookValidation;
import main.java.com.kattus.app.infrastructure.repository.BookRepository;

public class BookService {

    private final BookRepository repository;
    private final BookValidation validation;

    /**
     * Class constructor
     * @param repository
     * @param validation
     */
    public BookService(BookRepository repository, BookValidation validation) {
        this.repository = repository;
        this.validation = validation;
    }

    /* ===== ADD METHOD ===== */
    /**
     * Search and validate the given book attributes
     * Once found and validated, passes the given book attributes to the insertion SQL queries
     * @param bdto
     */
    public void addBook(BookDTO bdto) {

        if (repository.existsByIsbn(bdto.getIsbn())) {
            throw new BookExistsException("Book already exist!");
        }

        if (!validation.isBookValid(bdto)) {
            throw new IllegalArgumentException("ISBN required!");
        }

        repository.insert(bdto.getIsbn(), bdto.getTitle(), bdto.getAuthor(), bdto.getGenre());
    }

    /* ===== DELETE METHOD ===== */
    /**
     * Search and validate the given book attributes
     * Once found and validated, passes the given book attributes to the deletion SQL queries
     * @param bdto
     */
    public void deleteBook(BookDTO bdto) {
        if (!repository.existsByIsbn(bdto.getIsbn())) {
            throw new BookDoesNotExistException("Book does not exist!");
        }

        if (!validation.isBookValid(bdto)) {
            throw new IllegalArgumentException("ISBN required!");
        }

        repository.delete(bdto.getIsbn());
    }

    /* ===== UPDATE METHODS ===== */
    /**
     * Search and validate the given book attributes
     * Once found and validated, passes the given book attributes to the title update SQL queries
     * @param bdto
     */
    public void updateBookTitle(BookDTO bdto) {

    }

    /**
     * Search and validate the given book attributes
     * Once found and validated, passes the given book attributes to the author update SQL queries
     * @param bdto
     */
    public void updateBookAuthor(BookDTO bdto) {

    }

    /**
     * Search and validate the given book attributes
     * Once found and validated, passes the given book attributes to the genre update SQL queries
     * @param bdto
     */
    public void updateBookGenre(BookDTO bdto) {

    }
}
