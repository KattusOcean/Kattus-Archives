package main.java.com.kattus.app.infrastructure.repository;

import main.java.com.kattus.app.infrastructure.db.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookRepositoryJDBC implements BookDao {

    /* ===== INSERT METHODS ===== */
    public void insertBook(String isbn, String title, String author, String genre) throws SQLException {
        String sql = "INSERT INTO archives_space.book VALUES (?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setString(4, genre);
            ps.executeUpdate();
        }
    }

    /* ===== UPDATE METHODS ===== */
    public void updateBookTitle(String newTitle, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET title = ? WHERE isbn LIKE ? ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newTitle);
            ps.setString(2, isbn);
            ps.executeUpdate();
        }
    }

    public void updateBookAuthor(String newAuthor, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET author = ? WHERE isbn LIKE ? ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newAuthor);
            ps.setString(2, isbn);
            ps.executeUpdate();
        }
    }

    public void updateBookGenre(String newGenre, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET genre = ? WHERE isbn LIKE ? ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newGenre);
            ps.setString(2, isbn);
            ps.executeUpdate();
        }
    }

    /* ===== DELETE METHODS ===== */
    public void deleteBook(String isbn) throws SQLException {
        String sql = "DELETE FROM archives_space.book WHERE isbn LIKE ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ps.executeUpdate();
        }
    }

    /* ===== SEARCH METHODS ===== */
    public void searchBookByIsbn(String isbn) throws SQLException {
        String sql = "SELECT * FROM archives_space.book WHERE isbn LIKE ?";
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
        String sql = "SELECT * FROM archives_space.book WHERE title LIKE ?";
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
        String sql = "SELECT * FROM archives_space.book WHERE author LIKE ?";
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
        String sql = "SELECT * FROM archives_space.book WHERE genre LIKE ?";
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
