package qn5;

import java.time.LocalDateTime;

public class LeaveRequest extends AttendanceRecord {
    private LocalDateTime requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, LocalDateTime created, LocalDateTime updated,
            String instName, String code, String address,
            String deptName, String deptHead,
            String courseName, String courseCode, int credits,
            String instructorName, String email, String phone,
            String studentName, String studentID, int age,
            LocalDateTime sessionDate, String topic,
            String status, LocalDateTime requestDate,
            String reason, boolean approved) {

        super(id, created, updated, instName, code, address, deptName, deptHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age, sessionDate, topic, status);

        if (reason.isBlank())
            throw new IllegalArgumentException("Reason required");

        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
    }

    public LocalDateTime getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDateTime requestDate) {
        this.requestDate = requestDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

}
