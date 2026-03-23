package Session12.Bai1;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Bai1 {
    public void login(Connection connection, String code, String pass) throws Exception{
        String sql = "select * from Doctors where code = ? and pass ?";

        PreparedStatement preparedStatement= connection.prepareStatement(sql);
        preparedStatement.setString(1,code);
        preparedStatement.setString(2,pass);

        ResultSet resultSet= preparedStatement.executeQuery();
    }
}

//PreparedStatement được coi là “tấm khiên” chống SQL Injection vì nó tách riêng câu lệnh SQL và dữ liệu đầu vào.

