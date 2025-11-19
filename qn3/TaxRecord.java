package qn3;

import java.time.LocalDateTime;

public class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String authorityName, String region, String email,
            String categoryName, double rate, String code,
            String tin, String taxpayerName, String address,
            String employerName, String employerTIN, String contact,
            String employeeName, double salary, String employeeTIN,
            String declarationMonth, double totalIncome,
            LocalDateTime assessmentDate, double assessedTax,
            LocalDateTime paymentDate, double paymentAmount,
            String receiptNo, double totalTax) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax,
                paymentDate, paymentAmount);
        setReceiptNo(receiptNo);
        setTotalTax(totalTax);
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        if (receiptNo.isBlank())
            throw new IllegalArgumentException("Receipt required");
        this.receiptNo = receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(double totalTax) {
        if (totalTax < 0)
            throw new IllegalArgumentException("Total tax >= 0");
        this.totalTax = totalTax;
    }

    // Final tax computation method
    public double computeTax(double salary, double rate, double credits) {
        return (salary * rate) - credits;
    }

    public String generateTaxRecord() {
        return """
                --- Tax Record ---
                Employee: %s
                Employer: %s
                Salary: %.2f
                Tax Rate: %.2f%%
                Computed Tax: %.2f
                Payment Amount: %.2f
                Receipt No: %s
                Payment Date: %s
                """.formatted(
                getEmployeeName(),
                getEmployerName(),
                getSalary(),
                getRate() * 100,
                getTotalTax(),
                getPaymentAmount(),
                getReceiptNo(),
                getPaymentDate());
    }

}
