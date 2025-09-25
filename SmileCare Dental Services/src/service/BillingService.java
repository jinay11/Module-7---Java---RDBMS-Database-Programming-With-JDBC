package service;

import model.Appointment;
import model.Invoice;

public class BillingService {
	public Invoice generateInvoice(Appointment appointment, double medicationCost, double tax, double discount) {
		return new Invoice(appointment, medicationCost, tax, discount);
	}
}
