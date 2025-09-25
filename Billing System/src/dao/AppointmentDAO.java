package dao;

import db.DBConnection;
import model.Appointment;
import model.Patient;
import java.sql.*;
import java.time.LocalDateTime;

public class AppointmentDAO {
	public int bookAppointment(Appointment appt) {
		try (Connection conn = DBConnection.getConnection()) {
			String sql = "INSERT INTO appointments(patient_id, service_type, date_time, estimated_cost) VALUES(?, ?, ?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setInt(1, appt.getPatient().getPatientId());
			ps.setString(2, appt.getServiceType());
			ps.setTimestamp(3, Timestamp.valueOf(appt.getDateTime()));
			ps.setDouble(4, appt.getEstimatedCost());
			ps.executeUpdate();

			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next()) {
				return rs.getInt(1); // return generated appointment_id
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return -1;
	}
}
