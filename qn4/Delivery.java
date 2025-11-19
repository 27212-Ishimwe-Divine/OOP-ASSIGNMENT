package qn4;

import java.time.LocalDateTime;

public class Delivery extends PurchaseOrder {
    private LocalDateTime deliveryDate;
    private String deliveredBy;

    public Delivery(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String orgName, String address, String contactEmail,
            String deptName, String deptCode,
            String supplierName, String supplierTIN, String contact,
            String productName, double unitPrice, int quantity,
            String poNumber, LocalDateTime orderDate,
            LocalDateTime deliveryDate, String deliveredBy) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity,
                poNumber, orderDate);
        setDeliveryDate(deliveryDate);
        setDeliveredBy(deliveredBy);
    }

    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDateTime deliveryDate) {
        if (deliveryDate == null)
            throw new IllegalArgumentException("deliveryDate required");
        this.deliveryDate = deliveryDate;
    }

    public String getDeliveredBy() {
        return deliveredBy;
    }

    public void setDeliveredBy(String deliveredBy) {
        if (deliveredBy == null || deliveredBy.isBlank())
            throw new IllegalArgumentException("deliveredBy required");
        this.deliveredBy = deliveredBy;
    }

}
