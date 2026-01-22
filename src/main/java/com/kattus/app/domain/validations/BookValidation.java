package main.java.com.kattus.app.domain.validations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookValidation {
    public boolean bookExists(Connection conn, String isbn) throws SQLException {

        String sql = "SELECT COUNT(*) FROM archives_space.book WHERE isbn = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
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
