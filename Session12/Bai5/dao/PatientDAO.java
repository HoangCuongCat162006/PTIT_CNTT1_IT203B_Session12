package Session12.Bai5.dao;

import Session12.Bai5.model.Patient;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    public List<Patient> getAllPatients(Connection conn) throws Exception {
        List<Patient> list = new ArrayList<>();

        String sql = "SELECT id, name, age, department, disease FROM Patients";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Patient p = new Patient();
            p.setId(rs.getInt("id"));
            p.setName(rs.getString("name"));
            p.setAge(rs.getInt("age"));
            p.setDepartment(rs.getString("department"));
            p.setDisease(rs.getString("disease"));
            list.add(p);
        }

        return list;
    }

    public void addPatient(Connection conn, Patient patient) throws Exception {
        String sql = "INSERT INTO Patients(name, age, department, disease) VALUES(?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, patient.getName());
        ps.setInt(2, patient.getAge());
        ps.setString(3, patient.getDepartment());
        ps.setString(4, patient.getDisease());
        ps.executeUpdate();
    }

    public void updateDisease(Connection conn, int id, String disease) throws Exception {
        String sql = "UPDATE Patients SET disease = ? WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, disease);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    public double calculateDischargeFee(Connection conn, int days) throws Exception {
        String sql = "{call CALCULATE_DISCHARGE_FEE(?, ?)}";
        CallableStatement cs = conn.prepareCall(sql);
        cs.setInt(1, days);
        cs.registerOutParameter(2, Types.DECIMAL);
        cs.execute();
        return cs.getDouble(2);
    }
}