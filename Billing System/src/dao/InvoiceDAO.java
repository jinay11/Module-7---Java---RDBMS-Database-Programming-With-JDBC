package dao;

import db.DBConnection;
import model.Invoice;
import java.sql.*;

public class InvoiceDAO {
	public void saveInvoice(Invoice invoice) {
		try (Connection conn = DBConnection.getConnection()) {
			String sql = "INSERT INTO invoices(appointment_id, medication_cost, tax, insurance_discount, total) VALUES(?, ?, ?, ?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, invoice.getAppointment().getAppointmentId());
			ps.setDouble(2, invoice.getMedicationCost());
			ps.setDouble(3, invoice.getTax());
			ps.setDouble(4, invoice.getInsuranceDiscount());
			ps.setDouble(5, invoice.calculateTotal());
			ps.executeUpdate();
			System.out.println("Invoice saved successfully.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
