package Session12.Bai5.business;

import Session12.Bai5.dao.PatientDAO;
import Session12.Bai5.database.DBContext;
import Session12.Bai5.model.Patient;

import java.sql.Connection;
import java.util.List;

public class PatientService {
    private DBContext dbContext = new DBContext();
    private PatientDAO patientDAO = new PatientDAO();

    public List<Patient> getAllPatients() throws Exception {
        Connection conn = dbContext.getConnection();
        return patientDAO.getAllPatients(conn);
    }

    public void addPatient(Patient patient) throws Exception {
        Connection conn = dbContext.getConnection();
        patientDAO.addPatient(conn, patient);
    }

    public void updateDisease(int id, String disease) throws Exception {
        Connection conn = dbContext.getConnection();
        patientDAO.updateDisease(conn, id, disease);
    }

    public double calculateDischargeFee(int days) throws Exception {
        Connection conn = dbContext.getConnection();
        return patientDAO.calculateDischargeFee(conn, days);
    }
}