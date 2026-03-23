package Session12.Bai4;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class Bai4 {
    public void insertResults(Connection conn, List<TestResult> list) throws Exception {
        String sql = "INSERT INTO Results(data) VALUES(?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        for (TestResult tr : list) {
            ps.setString(1, tr.getData());
            ps.executeUpdate();
        }
    }
}