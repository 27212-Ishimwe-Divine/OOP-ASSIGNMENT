package qn6;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class PayrollApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Payroll Management System (RSSB) ===");

        System.out.print("Employee Full Name: ");
        String fullName = sc.nextLine();

        System.out.print("Employee ID: ");
        int empID = Integer.parseInt(sc.nextLine());

        System.out.print("Position: ");
        String position = sc.nextLine();

        System.out.print("Base Salary: ");
        double baseSalary = Double.parseDouble(sc.nextLine());

        System.out.print("Overtime Hours: ");
        double overtimeHours = Double.parseDouble(sc.nextLine());

        System.out.print("Overtime Rate: ");
        double overtimeRate = Double.parseDouble(sc.nextLine());

        System.out.print("Bonus: ");
        double bonus = Double.parseDouble(sc.nextLine());

        // Simple example values
        Payslip payslip = new Payslip(
                1, LocalDateTime.now(), LocalDateTime.now(),
                "MyOrg", "ORG1", "12345678", "info@myorg.com",
                "IT Dept", "IT1", "John Doe",
                empID, fullName, position, baseSalary, true,
                11, 2025, LocalDate.of(2025, 11, 1), LocalDate.of(2025, 11, 30),
                baseSalary, 100, 150, // transport & housing
                baseSalary * 0.05, baseSalary * 0.1, 0, // RSSB, PAYE, loan
                overtimeHours, overtimeRate, bonus,
                "PS12345", LocalDateTime.now());

        payslip.generatePayslip();
    }

}
