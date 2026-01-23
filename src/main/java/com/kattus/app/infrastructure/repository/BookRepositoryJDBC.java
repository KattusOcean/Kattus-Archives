package main.java.com.kattus.app.infrastructure.repository;

import main.java.com.kattus.app.infrastructure.db.DbConnection;

import java.sql.*;

public class BookRepositoryJDBC implements BookRepository {

    /* ===== INSERT METHODS ===== */
    public void insert(String isbn, String title, String author, String genre) {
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
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    /* ===== UPDATE METHODS ===== */
    public void updateTitle(String newTitle, String isbn) {
        String sql = "UPDATE archives_space.book SET title = UPPER(?) WHERE isbn = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newTitle);
            ps.setString(2, isbn);

            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    public void updateAuthor(String newAuthor, String isbn) {
        String sql = "UPDATE archives_space.book SET author = UPPER(?) WHERE isbn = UPPER(?) ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newAuthor);
            ps.setString(2, isbn);

            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    public void updateGenre(String newGenre, String isbn) {
        String sql = "UPDATE archives_space.book SET genre = UPPER(?) WHERE isbn = UPPER(?) ";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newGenre);
            ps.setString(2, isbn);

            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    /* ===== DELETE METHODS ===== */
    public void delete(String isbn) {
        String sql = "DELETE FROM archives_space.book WHERE isbn = UPPER(?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);

            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    /* ===== SEARCH METHODS ===== */
    public void searchByIsbn(String isbn) {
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
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    public void searchByTitle(String title) {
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
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    public void searchByAuthor(String author) {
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
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    public void searchByGenre(String genre) {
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
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    /* ===== CHECK METHODS ===== */
    public boolean existsByIsbn(String isbn) {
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
        } catch (SQLException e) {
            return true;
        }
    }
}
