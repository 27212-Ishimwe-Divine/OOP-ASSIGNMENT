package qn5;

import java.time.LocalDateTime;

public class Student extends Instructor {
    private String studentName;
    private String studentID;
    private int age;

    public Student(int id, LocalDateTime created, LocalDateTime updated,
            String instName, String code, String address,
            String deptName, String deptHead,
            String courseName, String courseCode, int credits,
            String instructorName, String email, String phone,
            String studentName, String studentID, int age) {

        super(id, created, updated, instName, code, address, deptName, deptHead,
                courseName, courseCode, credits, instructorName, email, phone);

        if (studentName.isBlank() || studentID.isBlank())
            throw new IllegalArgumentException("Student fields required");
        if (age <= 0)
            throw new IllegalArgumentException("Age must be > 0");

        this.studentName = studentName;
        this.studentID = studentID;
        this.age = age;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
