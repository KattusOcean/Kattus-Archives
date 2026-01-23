package main.java.com.kattus.app.application.service;

import main.java.com.kattus.app.domain.validations.BookValidation;
import main.java.com.kattus.app.infrastructure.repository.BookRepository;

public class BookService {

    private final BookRepository repository;
    private final BookValidation validation;

    public BookService(BookRepository repository, BookValidation validation) {
        this.repository = repository;
        this.validation = validation;
    }
}
