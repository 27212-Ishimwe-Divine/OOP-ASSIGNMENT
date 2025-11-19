package qn6;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class SalaryStructure extends PayrollPeriod {
    private double basicPay;
    private double transportAllowance;
    private double housingAllowance;

    public SalaryStructure(int id, LocalDateTime created, LocalDateTime updated,
            String orgName, String orgCode, String rssbNumber, String contactEmail,
            String deptName, String deptCode, String managerName,
            int employeeID, String fullName, String position, double baseSalary,
            boolean rssbRegistered,
            int month, int year, LocalDate startDate, LocalDate endDate,
            double basicPay, double transportAllowance, double housingAllowance) {

        super(id, created, updated, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate);

        if (basicPay < 0 || transportAllowance < 0 || housingAllowance < 0)
            throw new IllegalArgumentException("Salaries >= 0");

        this.basicPay = basicPay;
        this.transportAllowance = transportAllowance;
        this.housingAllowance = housingAllowance;
    }

    public double getBasicPay() {
        return basicPay;
    }

    public double getTransportAllowance() {
        return transportAllowance;
    }

    public double getHousingAllowance() {
        return housingAllowance;
    }

}
