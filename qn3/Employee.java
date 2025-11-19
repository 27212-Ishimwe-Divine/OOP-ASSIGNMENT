package qn3;

import java.time.LocalDateTime;

public class Employee extends Employer {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    public Employee(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String authorityName, String region, String email,
            String categoryName, double rate, String code,
            String tin, String taxpayerName, String address,
            String employerName, String employerTIN, String contact,
            String employeeName, double salary, String employeeTIN) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code,
                tin, taxpayerName, address, employerName, employerTIN, contact);
        setEmployeeName(employeeName);
        setSalary(salary);
        setEmployeeTIN(employeeTIN);
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        if (employeeName.isBlank())
            throw new IllegalArgumentException("Employee name required");
        this.employeeName = employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary <= 0)
            throw new IllegalArgumentException("Salary must be > 0");
        this.salary = salary;
    }

    public String getEmployeeTIN() {
        return employeeTIN;
    }

    public void setEmployeeTIN(String employeeTIN) {
        if (employeeTIN.length() != 9 || !employeeTIN.matches("\\d{9}"))
            throw new IllegalArgumentException("Employee TIN must be 9 digits");
        this.employeeTIN = employeeTIN;
    }

}
