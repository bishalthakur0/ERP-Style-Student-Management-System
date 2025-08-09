package com.studentmanagement.view;

import com.studentmanagement.model.Course;
import com.studentmanagement.service.CourseService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class CoursePanel extends JPanel {
    private JTextField courseCodeField, courseNameField, creditsField, departmentField, academicTermField;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JTable courseTable;
    private DefaultTableModel tableModel;
    private CourseService courseService;

    public CoursePanel() {
        courseService = new CourseService();
        setLayout(new BorderLayout());

        // Input Form
        JPanel inputPanel = new JPanel(new GridLayout(6, 2));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Course Information"));

        courseCodeField = new JTextField();
        courseNameField = new JTextField();
        creditsField = new JTextField();
        departmentField = new JTextField();
        academicTermField = new JTextField();

        inputPanel.add(new JLabel("Course Code:"));
        inputPanel.add(courseCodeField);
        inputPanel.add(new JLabel("Course Name:"));
        inputPanel.add(courseNameField);
        inputPanel.add(new JLabel("Credits:"));
        inputPanel.add(creditsField);
        inputPanel.add(new JLabel("Department:"));
        inputPanel.add(departmentField);
        inputPanel.add(new JLabel("Academic Term:"));
        inputPanel.add(academicTermField);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Course");
        updateButton = new JButton("Update Course");
        deleteButton = new JButton("Delete Course");
        clearButton = new JButton("Clear Fields");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Table
        String[] columnNames = {"Course Code", "Course Name", "Credits", "Department", "Academic Term"};
        tableModel = new DefaultTableModel(columnNames, 0);
        courseTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(courseTable);
        add(scrollPane, BorderLayout.CENTER);

        // Add Listeners
        addButton.addActionListener(e -> addCourse());
        updateButton.addActionListener(e -> updateCourse());
        deleteButton.addActionListener(e -> deleteCourse());
        clearButton.addActionListener(e -> clearFields());
        courseTable.getSelectionModel().addListSelectionListener(e -> displaySelectedCourse());

        loadCourses();
    }

    private void addCourse() {
        try {
            Course course = new Course(
                    courseCodeField.getText(),
                    courseNameField.getText(),
                    Integer.parseInt(creditsField.getText()),
                    departmentField.getText(),
                    academicTermField.getText()
            );
            courseService.addCourse(course);
            JOptionPane.showMessageDialog(this, "Course added successfully!");
            loadCourses();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Credits must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding course: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateCourse() {
        try {
            Course course = new Course(
                    courseCodeField.getText(),
                    courseNameField.getText(),
                    Integer.parseInt(creditsField.getText()),
                    departmentField.getText(),
                    academicTermField.getText()
            );
            courseService.updateCourse(course);
            JOptionPane.showMessageDialog(this, "Course updated successfully!");
            loadCourses();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Credits must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating course: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void deleteCourse() {
        String courseCode = courseCodeField.getText();
        if (courseCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a course to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this course?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                courseService.deleteCourse(courseCode);
                JOptionPane.showMessageDialog(this, "Course deleted successfully!");
                loadCourses();
                clearFields();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error deleting course: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void clearFields() {
        courseCodeField.setText("");
        courseNameField.setText("");
        creditsField.setText("");
        departmentField.setText("");
        academicTermField.setText("");
    }

    private void loadCourses() {
        tableModel.setRowCount(0); // Clear existing data
        try {
            List<Course> courses = courseService.getAllCourses();
            for (Course course : courses) {
                tableModel.addRow(new Object[]{
                        course.getCourseCode(),
                        course.getCourseName(),
                        course.getCredits(),
                        course.getDepartment(),
                        course.getAcademicTerm()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading courses: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void displaySelectedCourse() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow >= 0) {
            courseCodeField.setText(tableModel.getValueAt(selectedRow, 0).toString());
            courseNameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
            creditsField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            departmentField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            academicTermField.setText(tableModel.getValueAt(selectedRow, 4).toString());
        }
    }
}