package qn5;

import java.time.LocalDateTime;
import java.util.List;

public class AttendanceSummary extends LeaveRequest {
    public AttendanceSummary(int id, LocalDateTime created, LocalDateTime updated,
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
                studentName, studentID, age, sessionDate, topic, status,
                requestDate, reason, approved);
    }

    public double generateSummary(List<String> statuses) {
        long present = statuses.stream().filter(s -> s.equals("Present")).count();
        long total = statuses.size();
        return (present * 100.0) / total;
    }
}
