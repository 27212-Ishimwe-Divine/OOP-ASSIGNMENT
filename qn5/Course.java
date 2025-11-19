package qn5;

import java.time.LocalDateTime;

public class Course extends Department {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, LocalDateTime created, LocalDateTime updated,
            String instName, String code, String address,
            String deptName, String deptHead,
            String courseName, String courseCode, int credits) {

        super(id, created, updated, instName, code, address, deptName, deptHead);

        if (courseName.isBlank())
            throw new IllegalArgumentException("Course name required");
        if (courseCode.isBlank())
            throw new IllegalArgumentException("Course code required");
        if (credits <= 0)
            throw new IllegalArgumentException("Credits must be > 0");

        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

}
