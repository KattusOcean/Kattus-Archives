package main.java.com.kattus.app;

import main.java.com.kattus.app.presentation.config.DependencyConfig;
import main.java.com.kattus.app.presentation.controller.BookController;

public class Main {
    static void main() {
        // Calls DependencyConfig file
        DependencyConfig dc = new DependencyConfig();

        // Creates a new BookController using the DependencyConfig constructor (that includes BookService)
        BookController bc = dc.bc();

        bc.updateBookGenre("3030303030303", "titanic", "DiCaprio", "Filmography");

        // Works good
        bc.createBook("9090909090909", "Wetz Dreams", "JCole", "Music");
        bc.deleteBook("9090909090909", "Wetz Dreams", "JCole", "Music");

        // Gives error
        bc.deleteBook("9090909090909", "Wetz Dreams", "JCole", "Music");
    }
}
