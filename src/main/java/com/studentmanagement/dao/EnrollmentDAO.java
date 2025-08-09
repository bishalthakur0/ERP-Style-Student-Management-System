package com.studentmanagement.dao;

import com.studentmanagement.model.Enrollment;
import com.studentmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    public void addEnrollment(Enrollment enrollment) throws SQLException {
        String sql = "INSERT INTO Enrollments (enrollment_id, student_id, course_code, enrollment_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, enrollment.getEnrollmentId());
            pstmt.setString(2, enrollment.getStudentId());
            pstmt.setString(3, enrollment.getCourseCode());
            pstmt.setString(4, enrollment.getEnrollmentDate());
            pstmt.executeUpdate();
        }
    }

    public Enrollment getEnrollmentById(String enrollmentId) throws SQLException {
        String sql = "SELECT * FROM Enrollments WHERE enrollment_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, enrollmentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Enrollment(
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_code"),
                        rs.getString("enrollment_date")
                );
            }
        }
        return null;
    }

    public List<Enrollment> getAllEnrollments() throws SQLException {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT * FROM Enrollments";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                enrollments.add(new Enrollment(
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_code"),
                        rs.getString("enrollment_date")
                ));
            }
        }
        return enrollments;
    }

    public void updateEnrollment(Enrollment enrollment) throws SQLException {
        String sql = "UPDATE Enrollments SET student_id = ?, course_code = ?, enrollment_date = ? WHERE enrollment_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, enrollment.getStudentId());
            pstmt.setString(2, enrollment.getCourseCode());
            pstmt.setString(3, enrollment.getEnrollmentDate());
            pstmt.setString(4, enrollment.getEnrollmentId());
            pstmt.executeUpdate();
        }
    }

    public void deleteEnrollment(String enrollmentId) throws SQLException {
        String sql = "DELETE FROM Enrollments WHERE enrollment_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, enrollmentId);
            pstmt.executeUpdate();
        }
    }
}