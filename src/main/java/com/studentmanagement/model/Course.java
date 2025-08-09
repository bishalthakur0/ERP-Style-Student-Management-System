package com.studentmanagement.model;

public class Course {
    private String courseCode;
    private String courseName;
    private int credits;
    private String department;
    private String academicTerm;

    // Constructors
    public Course() {
    }

    public Course(String courseCode, String courseName, int credits, String department, String academicTerm) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
        this.academicTerm = academicTerm;
    }

    // Getters and Setters
    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAcademicTerm() {
        return academicTerm;
    }

    public void setAcademicTerm(String academicTerm) {
        this.academicTerm = academicTerm;
    }

    @Override
    public String toString() {
        return "Course{" +
               "courseCode='" + courseCode + '\'' +
               ", courseName='" + courseName + '\'' +
               ", credits=" + credits +
               ", department='" + department + '\'' +
               ", academicTerm='" + academicTerm + '\'' +
               '}';
    }
}