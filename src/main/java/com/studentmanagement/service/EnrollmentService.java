package com.studentmanagement.service;

import com.studentmanagement.dao.EnrollmentDAO;
import com.studentmanagement.model.Enrollment;

import java.sql.SQLException;
import java.util.List;

public class EnrollmentService {
    private EnrollmentDAO enrollmentDAO;

    public EnrollmentService() {
        this.enrollmentDAO = new EnrollmentDAO();
    }

    public void addEnrollment(Enrollment enrollment) throws SQLException {
        // Add business logic/validation before adding enrollment
        enrollmentDAO.addEnrollment(enrollment);
    }

    public Enrollment getEnrollmentById(String enrollmentId) throws SQLException {
        return enrollmentDAO.getEnrollmentById(enrollmentId);
    }

    public List<Enrollment> getAllEnrollments() throws SQLException {
        return enrollmentDAO.getAllEnrollments();
    }

    public void updateEnrollment(Enrollment enrollment) throws SQLException {
        // Add business logic/validation before updating enrollment
        enrollmentDAO.updateEnrollment(enrollment);
    }

    public void deleteEnrollment(String enrollmentId) throws SQLException {
        // Add business logic/validation before deleting enrollment
        enrollmentDAO.deleteEnrollment(enrollmentId);
    }
}