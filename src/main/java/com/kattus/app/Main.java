package main.java.com.kattus.app;

import main.java.com.kattus.app.infrastructure.repository.BookRepositoryJDBC;

import java.sql.SQLException;

public class Main {
    static void main() {
        try {
            BookRepositoryJDBC bookRepo = new BookRepositoryJDBC();
            bookRepo.searchBook("1234567890");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
