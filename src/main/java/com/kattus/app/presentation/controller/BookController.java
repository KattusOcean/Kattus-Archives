package main.java.com.kattus.app.presentation.controller;

import main.java.com.kattus.app.application.service.BookService;

public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }
}
