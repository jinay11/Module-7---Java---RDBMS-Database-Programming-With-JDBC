package model;

public class Invoice {
	private Appointment appointment;
	private double medicationCost;
	private double tax;
	private double insuranceDiscount;

	public Invoice(Appointment appointment, double medicationCost, double tax, double insuranceDiscount) {
		this.appointment = appointment;
		this.medicationCost = medicationCost;
		this.tax = tax;
		this.insuranceDiscount = insuranceDiscount;
	}

	public Appointment getAppointment() {
		return appointment;
	}

	public double getMedicationCost() {
		return medicationCost;
	}

	public double getTax() {
		return tax;
	}

	public double getInsuranceDiscount() {
		return insuranceDiscount;
	}

	public double calculateTotal() {
		double subtotal = appointment.getEstimatedCost() + medicationCost;
		subtotal += subtotal * tax;
		subtotal -= insuranceDiscount;
		return subtotal;
	}

	@Override
	public String toString() {
		return "\n====== SmileCare Invoice ======" + "\nPatient: " + appointment.getPatient().getName()
				+ "\nTreatment: " + appointment.getServiceType() + "\nBase Cost: " + appointment.getEstimatedCost()
				+ "\nMedications: " + medicationCost + "\nTax: " + (tax * 100) + "%" + "\nInsurance Discount: "
				+ insuranceDiscount + "\n--------------------------------" + "\nTotal Payable: " + calculateTotal()
				+ "\n================================";
	}
}
