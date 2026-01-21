package main.java.com.kattus.app;

import main.java.com.kattus.app.infrastructure.repository.BookRepositoryJDBC;

import java.sql.SQLException;

public class Main {
    static void main() {
        try {
            BookRepositoryJDBC bookRepo = new BookRepositoryJDBC();
            bookRepo.searchBookByGenre("Mystery");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
