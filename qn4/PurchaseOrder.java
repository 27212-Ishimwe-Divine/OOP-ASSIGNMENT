package qn4;

import java.time.LocalDateTime;

public class PurchaseOrder extends Product {

    private String poNumber;
    private LocalDateTime orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String orgName, String address, String contactEmail,
            String deptName, String deptCode,
            String supplierName, String supplierTIN, String contact,
            String productName, double unitPrice, int quantity,
            String poNumber, LocalDateTime orderDate) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity);
        setPoNumber(poNumber);
        setOrderDate(orderDate);
        computeTotalAmount();
    }

    public String getPoNumber() {
        return poNumber;
    }

    public void setPoNumber(String poNumber) {
        if (poNumber == null || poNumber.isBlank())
            throw new IllegalArgumentException("poNumber required");
        this.poNumber = poNumber;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        if (orderDate == null)
            throw new IllegalArgumentException("orderDate required");
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    private void setTotalAmount(double totalAmount) {
        if (totalAmount <= 0)
            throw new IllegalArgumentException("totalAmount must be > 0");
        this.totalAmount = totalAmount;
    }

    private void computeTotalAmount() {
        double total = getUnitPrice() * getQuantity();
        // ensure > 0 as per spec
        if (total <= 0)
            throw new IllegalArgumentException("total must be > 0 for PO");
        setTotalAmount(total);
    }

}
