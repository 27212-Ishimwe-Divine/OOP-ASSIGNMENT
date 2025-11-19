package qn1;

import java.time.LocalDate;

public class Purchase extends StockItem {
    private LocalDate purchaseDate;
    private int purchasedQuantity;
    private String supplierName;

    public Purchase(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
            String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail,
            String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable,
            int reorderLevel, LocalDate purchaseDate, int purchasedQuantity, String supplierName2) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable,
                reorderLevel);
        if (purchaseDate == null)
            throw new IllegalArgumentException("Purchase date required");

        if (purchasedQuantity <= 0)
            throw new IllegalArgumentException("Purchased quantity must be > 0");

        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        supplierName = supplierName2;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public int getPurchasedQuantity() {
        return purchasedQuantity;
    }

    public void setPurchasedQuantity(int purchasedQuantity) {
        this.purchasedQuantity = purchasedQuantity;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

}
