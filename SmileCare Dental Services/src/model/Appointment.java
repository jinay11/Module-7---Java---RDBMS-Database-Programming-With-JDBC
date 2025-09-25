package model;

import java.time.LocalDateTime;

public class Appointment {
	private int appointmentId;
	private Patient patient;
	private String serviceType;
	private LocalDateTime dateTime;
	private double estimatedCost;

	public Appointment(int appointmentId, Patient patient, String serviceType, LocalDateTime dateTime,
			double estimatedCost) {
		this.appointmentId = appointmentId;
		this.patient = patient;
		this.serviceType = serviceType;
		this.dateTime = dateTime;
		this.estimatedCost = estimatedCost;
	}

	public int getAppointmentId() {
		return appointmentId;
	}

	public Patient getPatient() {
		return patient;
	}

	public String getServiceType() {
		return serviceType;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public double getEstimatedCost() {
		return estimatedCost;
	}

	@Override
	public String toString() {
		return "Appointment #" + appointmentId + " for " + patient.getName() + " - " + serviceType + " at " + dateTime
				+ " | Cost: " + estimatedCost;
	}
}
