package main.java.com.kattus.app.infrastructure.repository;

import main.java.com.kattus.app.domain.validations.BookValidation;
import main.java.com.kattus.app.infrastructure.db.DbConnection;

import java.sql.*;

public class BookRepositoryJDBC implements BookRepository {

    /* ===== INSERT METHODS ===== */
    public void insert(String isbn, String title, String author, String genre) throws SQLException {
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
    public void updateTitle(String newTitle, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET title = UPPER(?) WHERE isbn = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newTitle);
            ps.setString(2, isbn);

            ps.executeUpdate();
        }
    }

    public void updateAuthor(String newAuthor, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET author = UPPER(?) WHERE isbn = UPPER(?) ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newAuthor);
            ps.setString(2, isbn);

            ps.executeUpdate();
        }
    }

    public void updateGenre(String newGenre, String isbn) throws SQLException {
        String sql = "UPDATE archives_space.book SET genre = UPPER(?) WHERE isbn = UPPER(?) ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newGenre);
            ps.setString(2, isbn);

            ps.executeUpdate();
        }
    }

    /* ===== DELETE METHODS ===== */
    public void delete(String isbn) throws SQLException {
        String sql = "DELETE FROM archives_space.book WHERE isbn = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);

            ps.executeUpdate();
        }
    }

    /* ===== SEARCH METHODS ===== */
    public void searchByIsbn(String isbn) throws SQLException {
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

    public void searchByTitle(String title) throws SQLException {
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

    public void searchByAuthor(String author) throws SQLException {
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

    public void searchByGenre(String genre) throws SQLException {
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

    public boolean existsByIsbn(String isbn) throws SQLException {
        String sql = "SELECT COUNT(*) FROM archives_space.book WHERE isbn = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                int rsCount = rs.getInt(1);

                if (rsCount >= 1) { return true; }
                else { return false; }
            }
        }
    }
}
