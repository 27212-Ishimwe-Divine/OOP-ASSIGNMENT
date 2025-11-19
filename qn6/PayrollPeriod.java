package qn6;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PayrollPeriod extends Employee {
    private int month;
    private int year;
    private LocalDate startDate;
    private LocalDate endDate;

    public PayrollPeriod(int id, LocalDateTime created, LocalDateTime updated,
            String orgName, String orgCode, String rssbNumber, String contactEmail,
            String deptName, String deptCode, String managerName,
            int employeeID, String fullName, String position, double baseSalary,
            boolean rssbRegistered,
            int month, int year, LocalDate startDate, LocalDate endDate) {

        super(id, created, updated, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered);

        if (month < 1 || month > 12)
            throw new IllegalArgumentException("Invalid month");
        if (year < 2000)
            throw new IllegalArgumentException("Year >= 2000");
        if (startDate == null || endDate == null)
            throw new IllegalArgumentException("Dates required");

        this.month = month;
        this.year = year;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

}
