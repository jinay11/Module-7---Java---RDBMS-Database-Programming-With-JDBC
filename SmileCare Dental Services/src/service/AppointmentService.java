package service;

import model.Appointment;
import model.Patient;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentService {
	private List<Appointment> appointments = new ArrayList<>();
	private int appointmentCounter = 1;

	public Appointment bookAppointment(Patient patient, String serviceType, LocalDateTime dateTime, double cost) {
		Appointment appt = new Appointment(appointmentCounter++, patient, serviceType, dateTime, cost);
		appointments.add(appt);
		return appt;
	}

	public List<Appointment> getAppointments() {
		return appointments;
	}
}
