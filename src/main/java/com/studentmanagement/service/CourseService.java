package com.studentmanagement.service;

import com.studentmanagement.dao.CourseDAO;
import com.studentmanagement.model.Course;

import java.sql.SQLException;
import java.util.List;

public class CourseService {
    private CourseDAO courseDAO;

    public CourseService() {
        this.courseDAO = new CourseDAO();
    }

    public void addCourse(Course course) throws SQLException {
        // Add business logic/validation before adding course
        courseDAO.addCourse(course);
    }

    public Course getCourseByCode(String courseCode) throws SQLException {
        return courseDAO.getCourseByCode(courseCode);
    }

    public List<Course> getAllCourses() throws SQLException {
        return courseDAO.getAllCourses();
    }

    public void updateCourse(Course course) throws SQLException {
        // Add business logic/validation before updating course
        courseDAO.updateCourse(course);
    }

    public void deleteCourse(String courseCode) throws SQLException {
        // Add business logic/validation before deleting course
        courseDAO.deleteCourse(courseCode);
    }
}