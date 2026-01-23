package main.java.com.kattus.app.application.service;

import main.java.com.kattus.app.application.port.BookDTO;
import main.java.com.kattus.app.domain.exceptions.BookDoesNotExistException;
import main.java.com.kattus.app.domain.exceptions.BookExistsException;
import main.java.com.kattus.app.domain.validations.BookValidation;
import main.java.com.kattus.app.infrastructure.repository.BookRepository;

public class BookService {

    private final BookRepository repository;
    private final BookValidation validation;

    public BookService(BookRepository repository, BookValidation validation) {
        this.repository = repository;
        this.validation = validation;
    }

    /* ===== ADD METHOD ===== */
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
}
