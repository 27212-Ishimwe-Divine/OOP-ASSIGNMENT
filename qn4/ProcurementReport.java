package qn4;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProcurementReport extends Invoice {
    private LocalDateTime reportDate;
    private String summary;
    private List<Invoice> invoices = new ArrayList<>();

    public ProcurementReport(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String orgName, String address, String contactEmail,
            String deptName, String deptCode,
            String supplierName, String supplierTIN, String contact,
            String productName, double unitPrice, int quantity,
            String poNumber, LocalDateTime orderDate,
            LocalDateTime deliveryDate, String deliveredBy,
            String inspectorName, String status, String remarks,
            String invoiceNo, double invoiceAmount,
            LocalDateTime reportDate, String summary, List<Invoice> invoices) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity,
                poNumber, orderDate, deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        setReportDate(reportDate);
        setSummary(summary);
        if (invoices != null)
            this.invoices.addAll(invoices);
    }

    public LocalDateTime getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDateTime reportDate) {
        if (reportDate == null)
            throw new IllegalArgumentException("reportDate required");
        this.reportDate = reportDate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        if (summary == null)
            summary = "";
        this.summary = summary;
    }

    public List<Invoice> getInvoices() {
        return new ArrayList<>(invoices);
    }

    // Method: calculateTotal() = sum of all invoice amounts
    public double calculateTotal() {
        double sum = 0.0;
        for (Invoice inv : invoices) {
            if (inv != null)
                sum += inv.getInvoiceAmount();
        }
        return sum;
    }

    public String generateReport() {
        return String.format("""
                --- Procurement Report ---
                Report Date: %s
                Dept: %s (%s)
                Supplier: %s (TIN: %s)
                Product: %s | Unit Price: %.2f | Qty: %d
                PO: %s | PO Total: %.2f
                Delivery: %s by %s
                Inspection: %s by %s
                Invoice: %s | Invoice Amount: %.2f
                Summary: %s
                Calculated Total of Invoices: %.2f
                """,
                getReportDate(),
                getDeptName(), getDeptCode(),
                getSupplierName(), getSupplierTIN(),
                getProductName(), getUnitPrice(), getQuantity(),
                getPoNumber(), getTotalAmount(),
                getDeliveryDate(), getDeliveredBy(),
                getStatus(), getInspectorName(),
                getInvoiceNo(), getInvoiceAmount(),
                getSummary(),
                calculateTotal());
    }
}
