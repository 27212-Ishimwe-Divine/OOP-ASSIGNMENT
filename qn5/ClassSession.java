package qn5;

import java.time.LocalDateTime;

public class ClassSession extends Student {
    private LocalDateTime sessionDate;
    private String topic;

    public ClassSession(int id, LocalDateTime created, LocalDateTime updated,
            String instName, String code, String address,
            String deptName, String deptHead,
            String courseName, String courseCode, int credits,
            String instructorName, String email, String phone,
            String studentName, String studentID, int age,
            LocalDateTime sessionDate, String topic) {

        super(id, created, updated, instName, code, address, deptName, deptHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age);

        if (topic.isBlank())
            throw new IllegalArgumentException("Topic required");

        this.sessionDate = sessionDate;
        this.topic = topic;
    }

    public LocalDateTime getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(LocalDateTime sessionDate) {
        this.sessionDate = sessionDate;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

}
