package main.java.com.kattus.app.presentation.controller;

import main.java.com.kattus.app.application.port.BookDTO;
import main.java.com.kattus.app.application.service.BookService;

public class BookController {

    private final BookService bs;

    public BookController(BookService bs) {
        this.bs = bs;
    }

    public void createBook(String isbn, String title, String author, String genre) {
        bs.addBook(new BookDTO(isbn, title, author, genre));
    }

    public void deleteBook(String isbn, String title, String author, String genre) {
        bs.deleteBook(new BookDTO(isbn, title, author, genre));
    }
}
