package com.studentmanagement.service;

import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.model.Student;

import java.sql.SQLException;
import java.util.List;

public class StudentService {
    private StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public void addStudent(Student student) throws SQLException {
        // Add business logic/validation before adding student
        studentDAO.addStudent(student);
    }

    public Student getStudentById(String studentId) throws SQLException {
        return studentDAO.getStudentById(studentId);
    }

    public List<Student> getAllStudents() throws SQLException {
        return studentDAO.getAllStudents();
    }

    public void updateStudent(Student student) throws SQLException {
        // Add business logic/validation before updating student
        studentDAO.updateStudent(student);
    }

    public void deleteStudent(String studentId) throws SQLException {
        // Add business logic/validation before deleting student
        studentDAO.deleteStudent(studentId);
    }
}