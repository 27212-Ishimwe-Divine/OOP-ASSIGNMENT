package qn5;

import java.time.LocalDateTime;

public class AttendanceRecord extends ClassSession {
    private String status;

    public AttendanceRecord(int id, LocalDateTime created, LocalDateTime updated,
            String instName, String code, String address,
            String deptName, String deptHead,
            String courseName, String courseCode, int credits,
            String instructorName, String email, String phone,
            String studentName, String studentID, int age,
            LocalDateTime sessionDate, String topic,
            String status) {

        super(id, created, updated, instName, code, address, deptName, deptHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age, sessionDate, topic);

        if (!status.equals("Present") && !status.equals("Absent"))
            throw new IllegalArgumentException("Status must be Present/Absent");

        this.status = status;
    }

    public String getStatus() {
        return status;
    }

}
