package main.java.com.kattus.app.domain.exceptions;

public class BookExistsException extends Exception {
    public BookExistsException (String errorMessage) {
        super(errorMessage);
    }
}
