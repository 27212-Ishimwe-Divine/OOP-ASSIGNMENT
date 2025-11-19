package qn6;

import java.time.LocalDateTime;

public class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDateTime issueDate;

    public Payslip(int id, LocalDateTime created, LocalDateTime updated,
            String orgName, String orgCode, String rssbNumber, String contactEmail,
            String deptName, String deptCode, String managerName,
            int employeeID, String fullName, String position, double baseSalary,
            boolean rssbRegistered,
            int month, int year, java.time.LocalDate startDate, java.time.LocalDate endDate,
            double basicPay, double transportAllowance, double housingAllowance,
            double rssbContribution, double payeTax, double loanDeduction,
            double overtimeHours, double overtimeRate, double bonus,
            String payslipNumber, LocalDateTime issueDate) {

        super(id, created, updated, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);

        if (payslipNumber.isBlank())
            throw new IllegalArgumentException("Payslip number required");
        if (issueDate == null)
            throw new IllegalArgumentException("Issue date required");

        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public void generatePayslip() {
        System.out.println("\n--- Payslip ---");
        System.out.println("Payslip Number: " + payslipNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Employee: " + getFullName() + " (" + getEmployeeID() + ")");
        System.out.println("Position: " + getPosition());
        System.out.println("Gross Salary: " + getGrossSalary());
        System.out.println("Total Deductions: " + getTotalDeductions());
        System.out.println("Net Salary: " + getNetSalary());
        System.out.println("[27212]");
    }
}
