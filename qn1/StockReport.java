package qn1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class StockReport extends Inventory {
    private LocalDate reportDate;
    private String remarks;
    private final String studentID = "27212";

    public StockReport(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
            String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail,
            String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable,
            int reorderLevel, LocalDate purchaseDate, int purchasedQuantity, String supplierName2, LocalDate saleDate,
            int soldQuantity, String customerName, int totalItems, double stockValue, LocalDate reportDate,
            String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable,
                reorderLevel, purchaseDate, purchasedQuantity, supplierName2, saleDate, soldQuantity, customerName,
                totalItems, stockValue);

        if (reportDate == null)
            throw new IllegalArgumentException("Report date required");

        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public void generateReport() {
        DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
        System.out.println("===== STOCK REPORT (" + studentID + ") =====");
        System.out.println("Generated: " + reportDate.format(fmt));
        System.out.println("Warehouse: " + getWarehouseName() + " | Location: " + getLocation() + " | Contact: "
                + getContactNumber());
        System.out.println("Category: " + getCategoryName() + " | Code: " + getCategoryCode());
        System.out.println("Supplier: " + getSupplierName() + " | Email: " + getSupplierEmail() + " | Phone: "
                + getSupplierPhone());
        System.out.println("Product: " + getProductName() + " | Unit Price: " + getUnitPrice() + " | Stock Limit: "
                + getStockLimit());
        System.out.println("Quantity Available: " + getQuantityAvailable() + " | Reorder Level: " + getReorderLevel());
        System.out.println("Purchased: " + getPurchasedQuantity() + " on " + getPurchaseDate());
        System.out.println("Sold: " + getSoldQuantity() + " to " + getCustomerName() + " on " + getSaleDate());
        System.out.println("Total Items: " + getTotalItems() + " | Stock Value: " + getStockValue());
        System.out.println("Remarks: " + (remarks.isEmpty() ? "None" : remarks));

    }
}
