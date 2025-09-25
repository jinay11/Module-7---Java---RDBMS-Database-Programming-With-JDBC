package ui;

import model.Patient;
import model.Appointment;
import model.Invoice;
import service.AppointmentService;
import service.BillingService;

import java.time.LocalDateTime;
import java.util.Scanner;

public class MainMenu {
	public static void main(String[] args) {
		AppointmentService apptService = new AppointmentService();
		BillingService billingService = new BillingService();
		Scanner sc = new Scanner(System.in);

		System.out.println("=== SmileCare Dental Appointment System ===");

		// Step 1: Get patient details
		System.out.print("Enter Patient ID: ");
		int id = sc.nextInt();
		sc.nextLine(); // clear buffer
		System.out.print("Enter Patient Name: ");
		String name = sc.nextLine();
		System.out.print("Enter Contact Number: ");
		String contact = sc.nextLine();
		Patient patient = new Patient(id, name, contact);

		// Step 2: Book appointment
		System.out.print("Enter Service Type (Cleaning/Root Canal/Filling): ");
		String service = sc.nextLine();
		System.out.print("Enter Estimated Cost: ");
		double cost = sc.nextDouble();
		Appointment appointment = apptService.bookAppointment(patient, service, LocalDateTime.now().plusDays(1), cost);

		System.out.println("\nAppointment Booked: " + appointment);

		// Step 3: Billing
		System.out.print("\nEnter Medication Cost: ");
		double meds = sc.nextDouble();
		System.out.print("Enter Tax Rate (e.g., 0.18 for 18%): ");
		double tax = sc.nextDouble();
		System.out.print("Enter Insurance Discount: ");
		double discount = sc.nextDouble();

		Invoice invoice = billingService.generateInvoice(appointment, meds, tax, discount);
		System.out.println(invoice);

		sc.close();
	}
}
