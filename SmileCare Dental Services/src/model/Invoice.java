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

	public double calculateTotal() {
		double subtotal = appointment.getEstimatedCost() + medicationCost;
		subtotal += subtotal * tax;
		subtotal -= insuranceDiscount;
		return subtotal;
	}

	@Override
	public String toString() {
		return "\n====== SmileCare Dental Services ======" + "\nPatient: " + appointment.getPatient().getName()
				+ "\nTreatment: " + appointment.getServiceType() + "\nBase Cost: " + appointment.getEstimatedCost()
				+ "\nMedications: " + medicationCost + "\nTax: " + (tax * 100) + "%" + "\nInsurance Discount: "
				+ insuranceDiscount + "\n-----------------------------------" + "\nTotal Payable: " + calculateTotal()
				+ "\n===================================";
	}
}
