package qn1;

import java.time.LocalDate;
import java.util.Scanner;

public class StockMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("=== STOCK MANAGEMENT (Student ID: 27212) ===");

            System.out.print("Enter Warehouse Name: ");
            String warehouseName = sc.nextLine();

            System.out.print("Enter Warehouse Location: ");
            String location = sc.nextLine();

            System.out.print("Enter Warehouse Contact (10 digits): ");
            String contact = sc.nextLine();

            System.out.print("Enter Category Name: ");
            String categoryName = sc.nextLine();

            System.out.print("Enter Category Code (alphanumeric, >=3): ");
            String categoryCode = sc.nextLine();

            System.out.print("Enter Supplier Name: ");
            String supplierName = sc.nextLine();

            System.out.print("Enter Supplier Email: ");
            String supplierEmail = sc.nextLine();

            System.out.print("Enter Supplier Phone (10 digits): ");
            String supplierPhone = sc.nextLine();

            System.out.print("Enter Product Name: ");
            String productName = sc.nextLine();

            System.out.print("Enter Unit Price (>0): ");
            double unitPrice = readDouble(sc);

            System.out.print("Enter Stock Limit (>=0): ");
            int stockLimit = readInt(sc);

            System.out.print("Enter Quantity Available (>=0): ");
            int quantityAvailable = readInt(sc);

            System.out.print("Enter Reorder Level (>=0): ");
            int reorderLevel = readInt(sc);

            System.out.print("Enter Purchased Quantity (>0): ");
            int purchasedQty = readInt(sc);

            System.out.print("Enter Sold Quantity (>0): ");
            int soldQty = readInt(sc);

            sc.nextLine(); // consume newline
            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine();

            System.out.print("Enter Remarks (optional): ");
            String remarks = sc.nextLine();

            // Create report object
            StockReport report = new StockReport(
                    1,
                    LocalDate.now(),
                    LocalDate.now(),
                    warehouseName, location, contact,
                    categoryName, categoryCode,
                    supplierName, supplierEmail, supplierPhone,
                    productName, unitPrice, stockLimit,
                    quantityAvailable, reorderLevel,
                    LocalDate.now(), purchasedQty, supplierName,
                    LocalDate.now(), soldQty, customerName,
                    quantityAvailable, unitPrice * quantityAvailable,
                    LocalDate.now(), remarks);

            // generate report (prints with student ID appended)
            report.generateReport();

        } catch (IllegalArgumentException ex) {
            System.err.println("Validation error: " + ex.getMessage() + " [27212]");
        } catch (Exception ex) {
            System.err.println("Unexpected error: " + ex.getMessage() + " [27212]");
        } finally {
            sc.close();
        }
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (NumberFormatException ex) {
                System.out.print("Invalid integer. Please enter again: ");
            }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Double.parseDouble(s);
            } catch (NumberFormatException ex) {
                System.out.print("Invalid number. Please enter again: ");
            }
        }
    }
}
