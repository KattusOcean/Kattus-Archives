package main.java.com.kattus.app;

import main.java.com.kattus.app.infrastructure.repository.BookRepositoryJDBC;

import java.sql.SQLException;

public class Main {
    static void main() {
        try {
            BookRepositoryJDBC bookRepo = new BookRepositoryJDBC();
//            bookRepo.insertBook("2020202020203", "Pep", "Drake", "Music");
//            bookRepo.deleteBook("2020202020203");
            bookRepo.updateBookTitle("Guardiola", "2020202020203");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
