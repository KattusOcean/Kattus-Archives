package main.java.com.kattus.app.presentation.config;

import main.java.com.kattus.app.application.service.BookService;
import main.java.com.kattus.app.domain.validations.BookValidation;
import main.java.com.kattus.app.infrastructure.repository.BookRepository;
import main.java.com.kattus.app.infrastructure.repository.BookRepositoryJDBC;
import main.java.com.kattus.app.presentation.controller.BookController;

public class DependencyConfig {
    public BookService bs () {
        BookRepository br = new BookRepositoryJDBC();
        BookValidation bv = new BookValidation();
        return new BookService(br, bv);
    }

    public BookController bc() {
        BookService bs = bs();
        return new BookController(bs);
    }
}
