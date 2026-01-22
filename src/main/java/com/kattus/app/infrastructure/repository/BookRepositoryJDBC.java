package main.java.com.kattus.app.infrastructure.repository;

import main.java.com.kattus.app.domain.exceptions.BookExistsException;
import main.java.com.kattus.app.domain.validations.BookValidation;
import main.java.com.kattus.app.infrastructure.db.DbConnection;

import java.sql.*;

public class BookRepositoryJDBC implements BookDao {

    /* ===== INSERT METHODS ===== */
    public void insertBook(String isbn, String title, String author, String genre) throws SQLException {
        String sql = "INSERT INTO archives_space.book VALUES (UPPER(?), UPPER(?), UPPER(?), UPPER(?))";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setString(4, genre);

            try {
                ps.executeUpdate();
                System.out.println("[+] Book inserted correctly.");
            } catch (SQLIntegrityConstraintViolationException e) {
                System.out.println("ISBN must be unique | " + e.getMessage());
            }
        }
    }

    /* ===== UPDATE METHODS ===== */
    public void updateBookTitle(String newTitle, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET title = UPPER(?) WHERE isbn = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newTitle);
            ps.setString(2, isbn);

            BookValidation bv = new BookValidation();
            if (bv.bookExists(conn, isbn)) {
                ps.executeUpdate();
                System.out.println("[+] Book title updated correctly.");
            }
            else {
                System.out.println("Couldn't find the provided ISBN.");
            }
        }
    }

    public void updateBookAuthor(String newAuthor, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET author = UPPER(?) WHERE isbn = UPPER(?) ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newAuthor);
            ps.setString(2, isbn);

            BookValidation bv = new BookValidation();
            if (bv.bookExists(conn, isbn)) {
                ps.executeUpdate();
                System.out.println("[+] Book author updated correctly.");
            }
            else {
                System.out.println("Couldn't find the provided ISBN.");
            }
        }
    }

    public void updateBookGenre(String newGenre, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET genre = UPPER(?) WHERE isbn = UPPER(?) ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newGenre);
            ps.setString(2, isbn);

            BookValidation bv = new BookValidation();
            if (bv.bookExists(conn, isbn)) {
                ps.executeUpdate();
                System.out.println("[+] Book genre updated correctly.");
            }
            else {
                System.out.println("Couldn't find the provided ISBN.");
            }
        }
    }

    /* ===== DELETE METHODS ===== */
    public void deleteBook(String isbn) throws SQLException {
        String sql = "DELETE FROM archives_space.book WHERE isbn = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);

            BookValidation bv = new BookValidation();
            if (bv.bookExists(conn, isbn)) {
                ps.executeUpdate();
                System.out.println("[-] Book deleted correctly.");
            }
            else {
                System.out.println("Couldn't find the provided ISBN.");
            }
        }
    }

    /* ===== SEARCH METHODS ===== */
    public void searchBookByIsbn(String isbn) throws SQLException {
        String sql = "SELECT * FROM archives_space.book WHERE isbn = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String rsIsbn = rs.getString(1);
                    String rsTitle = rs.getString(2);
                    String rsAuthor = rs.getString(3);
                    String rsGenre = rs.getString(4);
                    System.out.println(rsIsbn + " | " + rsTitle + " | " + rsAuthor + " | " + rsGenre);
                }
            }
        }
    }

    public void searchBookByTitle(String title) throws SQLException {
        String sql = "SELECT * FROM archives_space.book WHERE title = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String rsIsbn = rs.getString(1);
                    String rsTitle = rs.getString(2);
                    String rsAuthor = rs.getString(3);
                    String rsGenre = rs.getString(4);
                    System.out.println(rsIsbn + " | " + rsTitle + " | " + rsAuthor + " | " + rsGenre);
                }
            }
        }
    }

    public void searchBookByAuthor(String author) throws SQLException {
        String sql = "SELECT * FROM archives_space.book WHERE author = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, author);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String rsIsbn = rs.getString(1);
                    String rsTitle = rs.getString(2);
                    String rsAuthor = rs.getString(3);
                    String rsGenre = rs.getString(4);
                    System.out.println(rsIsbn + " | " + rsTitle + " | " + rsAuthor + " | " + rsGenre);
                }
            }
        }
    }

    public void searchBookByGenre(String genre) throws SQLException {
        String sql = "SELECT * FROM archives_space.book WHERE genre = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, genre);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String rsIsbn = rs.getString(1);
                    String rsTitle = rs.getString(2);
                    String rsAuthor = rs.getString(3);
                    String rsGenre = rs.getString(4);
                    System.out.println(rsIsbn + " | " + rsTitle + " | " + rsAuthor + " | " + rsGenre);
                }
            }
        }
    }
}
