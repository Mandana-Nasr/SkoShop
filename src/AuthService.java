

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthService {
    public Kund authenticateUser(String namn, String lösenord) {
        String sql = """
            SELECT *
            FROM kund
            WHERE namn = ? AND lösenord = ?""";

        try (Connection conn = DatabasConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, namn);
            ps.setString(2, lösenord);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Kund(
                        rs.getInt("kundID"),
                        rs.getString("namn"),
                        rs.getString("lösenord")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
