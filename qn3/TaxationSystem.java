package qn3;

import java.time.LocalDateTime;
import java.util.Scanner;

public class TaxationSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String studentID = "[27212]";

        System.out.println("=== Tax Management System ===");

        // --- Employer Info ---
        System.out.print("Employer Name: ");
        String employerName = sc.nextLine();

        System.out.print("Employer TIN (9 digits): ");
        String employerTIN = sc.nextLine();

        System.out.print("Employer Contact (10 digits): ");
        String contact = sc.nextLine();

        // --- Employee Info ---
        System.out.print("Employee Name: ");
        String employeeName = sc.nextLine();

        System.out.print("Employee Salary: ");
        double salary = Double.parseDouble(sc.nextLine());

        System.out.print("Employee TIN (9 digits): ");
        String employeeTIN = sc.nextLine();

        // --- Tax Declaration ---
        System.out.print("Declaration Month (YYYY-MM): ");
        String declarationMonth = sc.nextLine();

        System.out.print("Total Income: ");
        double totalIncome = Double.parseDouble(sc.nextLine());

        // --- Payment ---
        System.out.print("Payment Amount: ");
        double paymentAmount = Double.parseDouble(sc.nextLine());

        LocalDateTime now = LocalDateTime.now();
        String receiptNo = "RCPT" + System.currentTimeMillis();

        // --- Create TaxRecord ---
        TaxRecord taxRecord = new TaxRecord(
                1, now, now,
                "Rwanda Revenue Authority", "Kigali", "info@rra.gov.rw",
                "Income Tax", 0.30, "INC",
                "123456789", "Taxpayer Name", "Kigali",
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                now, 0,
                now, paymentAmount,
                receiptNo, 0);

        // Compute tax
        double credits = 0;
        double totalTax = taxRecord.computeTax(salary, 0.30, credits);
        taxRecord.setTotalTax(totalTax);

        // Print tax record
        System.out.println("\n" + taxRecord.generateTaxRecord() + studentID);

        sc.close();
    }

}
