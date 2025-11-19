package qn6;

import java.time.LocalDateTime;

public class Employee extends Department {
    private int employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, LocalDateTime created, LocalDateTime updated,
            String orgName, String orgCode, String rssbNumber, String contactEmail,
            String deptName, String deptCode, String managerName,
            int employeeID, String fullName, String position, double baseSalary,
            boolean rssbRegistered) {
        super(id, created, updated, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName);

        if (employeeID < 1000)
            throw new IllegalArgumentException("Employee ID >= 1000");
        if (fullName.isBlank() || position.isBlank())
            throw new IllegalArgumentException("Employee fields required");
        if (baseSalary <= 0)
            throw new IllegalArgumentException("Base salary must be > 0");

        this.employeeID = employeeID;
        this.fullName = fullName;
        this.position = position;
        this.baseSalary = baseSalary;
        this.rssbRegistered = rssbRegistered;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPosition() {
        return position;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public boolean isRssbRegistered() {
        return rssbRegistered;
    }

}
