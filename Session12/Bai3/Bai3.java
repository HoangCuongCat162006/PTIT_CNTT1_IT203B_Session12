package Session12.Bai3;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

public class Bai3 {
    public void getSurgeryFee(Connection conn, int surgeryId) throws Exception {
        String sql = "{call GET_SURGERY_FEE(?, ?)}";

        CallableStatement csmt = conn.prepareCall(sql);
        csmt.setInt(1, surgeryId);
        csmt.registerOutParameter(2, Types.DECIMAL);

        csmt.execute();

        double cost = csmt.getDouble(2);
        System.out.println("Chi phí phẫu thuật: " + cost);
    }
}
