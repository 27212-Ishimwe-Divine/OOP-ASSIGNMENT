package qn5;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AttendanceApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<String> allStatus = new ArrayList<>();

        System.out.println("=== Attendance Management System ===");

        System.out.print("Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Student ID: ");
        String studentID = sc.nextLine();

        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Course Name: ");
        String courseName = sc.nextLine();

        System.out.print("Course Code: ");
        String courseCode = sc.nextLine();

        System.out.print("Credits: ");
        int credits = Integer.parseInt(sc.nextLine());

        System.out.print("Instructor Name: ");
        String instName = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Phone (10 digits): ");
        String phone = sc.nextLine();

        // record 3 sessions
        for (int i = 1; i <= 3; i++) {
            System.out.print("Status for Session " + i + " (Present/Absent): ");
            allStatus.add(sc.nextLine());
        }

        AttendanceSummary summary = new AttendanceSummary(
                1, LocalDateTime.now(), LocalDateTime.now(),
                "UR", "INS123", "Kigali",
                "IT Dept", "John",
                courseName, courseCode, credits,
                instName, email, phone,
                studentName, studentID, age,
                LocalDateTime.now(), "OOP",
                "Present", LocalDateTime.now(), "Sick", true);

        double percentage = summary.generateSummary(allStatus);

        System.out.println("\n--- Attendance Summary ---");
        System.out.println("Student: " + studentName);
        System.out.println("Total Sessions: " + allStatus.size());
        System.out.println("Attendance (%): " + percentage);
        System.out.println("[27212]");
    }
}
