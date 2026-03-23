package Session12.Bai2;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Bai2 {
    public void Login(Connection connection, double temp,int heartRate,int patientId) throws Exception{
            String sql= "update vitals set temperature = ?,heart_rate = ? where p_id= ?";

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setDouble(1,temp);
        preparedStatement.setDouble(2,heartRate);
        preparedStatement.setDouble(3,patientId);

        preparedStatement.executeUpdate();
        }
}

