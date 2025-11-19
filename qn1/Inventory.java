package qn1;

import java.time.LocalDate;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
            String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail,
            String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable,
            int reorderLevel, LocalDate purchaseDate, int purchasedQuantity, String supplierName2, LocalDate saleDate,
            int soldQuantity, String customerName, int totalItems, double stockValue) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable,
                reorderLevel, purchaseDate, purchasedQuantity, supplierName2, saleDate, soldQuantity, customerName);

        if (totalItems < 0 || stockValue < 0)
            throw new IllegalArgumentException("Totals must be >= 0");

        this.totalItems = totalItems;
        this.stockValue = stockValue;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(int totalItems) {
        this.totalItems = totalItems;
    }

    public double getStockValue() {
        return stockValue;
    }

    public void setStockValue(double stockValue) {
        this.stockValue = stockValue;
    }

}
