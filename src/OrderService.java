import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class OrderService {

    public void läggTillIOrder(int kundID, Integer beställningsID, int skoID) {
        String call = "{ CALL AddToCart(?, ?, ?) }";

        try (Connection conn = DatabasConnection.getConnection();
             CallableStatement cs = conn.prepareCall(call)) {

            cs.setInt(1, kundID);

            if (beställningsID != null) {
                cs.setInt(2, beställningsID);
            } else {
                cs.setNull(2, java.sql.Types.INTEGER);
            }

            cs.setInt(3, skoID);
            cs.execute();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

