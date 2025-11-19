package qn6;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, LocalDateTime created, LocalDateTime updated,
            String orgName, String orgCode, String rssbNumber, String contactEmail,
            String deptName, String deptCode, String managerName,
            int employeeID, String fullName, String position, double baseSalary,
            boolean rssbRegistered,
            int month, int year, LocalDate startDate, LocalDate endDate,
            double basicPay, double transportAllowance, double housingAllowance,
            double rssbContribution, double payeTax, double loanDeduction) {

        super(id, created, updated, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance);

        if (rssbContribution < 0 || payeTax < 0 || loanDeduction < 0)
            throw new IllegalArgumentException("Deductions >= 0");

        this.rssbContribution = rssbContribution;
        this.payeTax = payeTax;
        this.loanDeduction = loanDeduction;
    }

    public double getRssbContribution() {
        return rssbContribution;
    }

    public double getPayeTax() {
        return payeTax;
    }

    public double getLoanDeduction() {
        return loanDeduction;
    }
}
