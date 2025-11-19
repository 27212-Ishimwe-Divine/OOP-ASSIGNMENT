package qn3;

import java.time.LocalDateTime;

public class Payment extends TaxAssessment {
    private LocalDateTime paymentDate;
    private double paymentAmount;

    public Payment(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String authorityName, String region, String email,
            String categoryName, double rate, String code,
            String tin, String taxpayerName, String address,
            String employerName, String employerTIN, String contact,
            String employeeName, double salary, String employeeTIN,
            String declarationMonth, double totalIncome,
            LocalDateTime assessmentDate, double assessedTax,
            LocalDateTime paymentDate, double paymentAmount) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax);
        setPaymentDate(paymentDate);
        setPaymentAmount(paymentAmount);
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        if (paymentDate == null)
            throw new IllegalArgumentException("Payment date required");
        this.paymentDate = paymentDate;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        if (paymentAmount <= 0)
            throw new IllegalArgumentException("Payment amount > 0");
        this.paymentAmount = paymentAmount;
    }

}
