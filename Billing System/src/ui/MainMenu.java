package ui;

import dao.PatientDAO;
import dao.AppointmentDAO;
import dao.InvoiceDAO;
import model.Patient;
import model.Appointment;
import model.Invoice;

import java.time.LocalDateTime;
import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientDAO patientDAO = new PatientDAO();
        AppointmentDAO appointmentDAO = new AppointmentDAO();
        InvoiceDAO invoiceDAO = new InvoiceDAO();

        System.out.println("=== SmileCare Dental System (DB Version) ===");

        // Add patient
        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();
        Patient patient = new Patient(0, name, contact);
        int patientId = patientDAO.addPatient(patient);
        patient = new Patient(patientId, name, contact);

        // Book appointment
        System.out.print("Enter Service Type: ");
        String service = sc.nextLine();
        System.out.print("Enter Estimated Cost: ");
        double cost = sc.nextDouble();
        Appointment appt = new Appointment(0, patient, service, LocalDateTime.now().plusDays(1), cost);
        int apptId = appointmentDAO.bookAppointment(appt);
        appt = new Appointment(apptId, patient, service, appt.getDateTime(), cost);

        // Generate invoice
        System.out.print("Enter Medication Cost: ");
        double meds = sc.nextDouble();
        System.out.print("Enter Tax Rate (e.g., 0.18): ");
        double tax = sc.nextDouble();
        System.out.print("Enter Insurance Discount: ");
        double discount = sc.nextDouble();

        Invoice invoice = new Invoice(appt, meds, tax, discount);
        invoiceDAO.saveInvoice(invoice);

        System.out.println(invoice);

        sc.close();
    }
}
