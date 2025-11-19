package qn4;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProcurementApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String studentID = "[27212]";

        System.out.println("=== Procurement Management System ===");

        String orgName = "Ministry of Supplies";
        String address = "Kigali, Rwanda";
        String contactEmail = "procure@ministry.gov.rw";

        System.out.print("Department Name: ");
        String deptName = sc.nextLine();

        System.out.print("Department Code: ");
        String deptCode = sc.nextLine();

        System.out.print("Supplier Name: ");
        String supplierName = sc.nextLine();

        System.out.print("Supplier TIN (9 digits): ");
        String supplierTIN = sc.nextLine();

        System.out.print("Supplier Contact (10 digits): ");
        String supplierContact = sc.nextLine();

        System.out.print("Product Name: ");
        String productName = sc.nextLine();

        System.out.print("Unit Price: ");
        double unitPrice = Double.parseDouble(sc.nextLine());

        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());

        String poNumber = "PO" + System.currentTimeMillis();
        LocalDateTime now = LocalDateTime.now();

        System.out.print("Delivered By: ");
        String deliveredBy = sc.nextLine();
        LocalDateTime deliveryDate = LocalDateTime.now();

        System.out.print("Inspector Name: ");
        String inspector = sc.nextLine();

        System.out.print("Inspection Status (Passed/Failed): ");
        String status = sc.nextLine();

        System.out.print("Inspection Remarks: ");
        String remarks = sc.nextLine();

        System.out.print("Invoice No: ");
        String invoiceNo = sc.nextLine();

        System.out.print("Invoice Amount: ");
        double invoiceAmount = Double.parseDouble(sc.nextLine());

        Invoice invoice = new Invoice(
                1, now, now,
                orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, supplierContact,
                productName, unitPrice, quantity,
                poNumber, now,
                deliveryDate, deliveredBy,
                inspector, status, remarks,
                invoiceNo, invoiceAmount);

        Invoice invoice2 = new Invoice(
                2, now, now,
                orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, supplierContact,
                productName + " - Extra", unitPrice, 2,
                poNumber + "-2", now,
                deliveryDate, deliveredBy,
                inspector, status, "Second invoice",
                invoiceNo + "-2", Math.max(1, unitPrice * 2));

        List<Invoice> invoices = new ArrayList<>();
        invoices.add(invoice);
        invoices.add(invoice2);

        ProcurementReport report = new ProcurementReport(
                10, now, now,
                orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, supplierContact,
                productName, unitPrice, quantity,
                poNumber, now,
                deliveryDate, deliveredBy,
                inspector, status, remarks,
                invoiceNo, invoiceAmount,
                now, "Procurement completed successfully", invoices);

        System.out.println("\n" + report.generateReport() + studentID);

        sc.close();
    }

}
