import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class SkoService {

    public List<Sko> hämtaSkorILager() {
        List<Sko> skor = new ArrayList<>();
        String sql = "SELECT * FROM sko WHERE antal > 0";

        try (Connection conn = DatabasConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Sko s = new Sko(
                        rs.getInt("skoID"),
                        rs.getString("märke"),
                        rs.getInt("storlek"),
                        rs.getString("färg"),
                        rs.getInt("pris"),
                        rs.getInt("antal"),
                        rs.getString("skoNamn")
                );
                skor.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return skor;
    }

}
