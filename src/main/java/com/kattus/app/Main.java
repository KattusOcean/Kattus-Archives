package main.java.com.kattus.app;

import main.java.com.kattus.app.infrastructure.repository.BookRepositoryJDBC;

import java.sql.SQLException;

public class Main {
    static void main() {
        try {
            BookRepositoryJDBC bookRepo = new BookRepositoryJDBC();
            bookRepo.insertBook("5050505050505", "America", "Donald", "History");
            bookRepo.updateBookTitle("nokia", "1010101010101");
            bookRepo.updateBookGenre("religion", "2020202020203");
            bookRepo.updateBookAuthor("DiCaprio", "3030303030303");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
