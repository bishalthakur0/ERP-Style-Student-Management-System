package com.studentmanagement.model;

public class Enrollment {
    private String enrollmentId;
    private String studentId;
    private String courseCode;
    private String enrollmentDate;

    // Constructors
    public Enrollment() {
    }

    public Enrollment(String enrollmentId, String studentId, String courseCode, String enrollmentDate) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.enrollmentDate = enrollmentDate;
    }

    // Getters and Setters
    public String getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
               "enrollmentId='" + enrollmentId + '\'' +
               ", studentId='" + studentId + '\'' +
               ", courseCode='" + courseCode + '\'' +
               ", enrollmentDate='" + enrollmentDate + '\'' +
               '}';
    }
}