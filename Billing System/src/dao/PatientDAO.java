package dao;

import db.DBConnection;
import model.Patient;
import java.sql.*;

public class PatientDAO {
	public int addPatient(Patient patient) {
		try (Connection conn = DBConnection.getConnection()) {
			String sql = "INSERT INTO patients(name, contact) VALUES(?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, patient.getName());
			ps.setString(2, patient.getContact());
			ps.executeUpdate();

			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next()) {
				return rs.getInt(1); // return generated patient_id
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return -1;
	}

	public Patient getPatientById(int id) {
		try (Connection conn = DBConnection.getConnection()) {
			String sql = "SELECT * FROM patients WHERE patient_id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new Patient(rs.getInt("patient_id"), rs.getString("name"), rs.getString("contact"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
