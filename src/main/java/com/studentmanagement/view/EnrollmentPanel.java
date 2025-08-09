package com.studentmanagement.view;

import com.studentmanagement.model.Enrollment;
import com.studentmanagement.service.EnrollmentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class EnrollmentPanel extends JPanel {
    private JTextField enrollmentIdField, studentIdField, courseCodeField, enrollmentDateField;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JTable enrollmentTable;
    private DefaultTableModel tableModel;
    private EnrollmentService enrollmentService;

    public EnrollmentPanel() {
        enrollmentService = new EnrollmentService();
        setLayout(new BorderLayout());

        // Input Form
        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enrollment Information"));

        enrollmentIdField = new JTextField();
        studentIdField = new JTextField();
        courseCodeField = new JTextField();
        enrollmentDateField = new JTextField();

        inputPanel.add(new JLabel("Enrollment ID:"));
        inputPanel.add(enrollmentIdField);
        inputPanel.add(new JLabel("Student ID:"));
        inputPanel.add(studentIdField);
        inputPanel.add(new JLabel("Course Code:"));
        inputPanel.add(courseCodeField);
        inputPanel.add(new JLabel("Enrollment Date (YYYY-MM-DD):"));
        inputPanel.add(enrollmentDateField);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Enrollment");
        updateButton = new JButton("Update Enrollment");
        deleteButton = new JButton("Delete Enrollment");
        clearButton = new JButton("Clear Fields");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Table
        String[] columnNames = {"Enrollment ID", "Student ID", "Course Code", "Enrollment Date"};
        tableModel = new DefaultTableModel(columnNames, 0);
        enrollmentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(enrollmentTable);
        add(scrollPane, BorderLayout.CENTER);

        // Add Listeners
        addButton.addActionListener(e -> addEnrollment());
        updateButton.addActionListener(e -> updateEnrollment());
        deleteButton.addActionListener(e -> deleteEnrollment());
        clearButton.addActionListener(e -> clearFields());
        enrollmentTable.getSelectionModel().addListSelectionListener(e -> displaySelectedEnrollment());

        loadEnrollments();
    }

    private void addEnrollment() {
        Enrollment enrollment = new Enrollment(
                enrollmentIdField.getText(),
                studentIdField.getText(),
                courseCodeField.getText(),
                enrollmentDateField.getText()
        );
        try {
            enrollmentService.addEnrollment(enrollment);
            JOptionPane.showMessageDialog(this, "Enrollment added successfully!");
            loadEnrollments();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding enrollment: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateEnrollment() {
        Enrollment enrollment = new Enrollment(
                enrollmentIdField.getText(),
                studentIdField.getText(),
                courseCodeField.getText(),
                enrollmentDateField.getText()
        );
        try {
            enrollmentService.updateEnrollment(enrollment);
            JOptionPane.showMessageDialog(this, "Enrollment updated successfully!");
            loadEnrollments();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating enrollment: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void deleteEnrollment() {
        String enrollmentId = enrollmentIdField.getText();
        if (enrollmentId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select an enrollment to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this enrollment?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                enrollmentService.deleteEnrollment(enrollmentId);
                JOptionPane.showMessageDialog(this, "Enrollment deleted successfully!");
                loadEnrollments();
                clearFields();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error deleting enrollment: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void clearFields() {
        enrollmentIdField.setText("");
        studentIdField.setText("");
        courseCodeField.setText("");
        enrollmentDateField.setText("");
    }

    private void loadEnrollments() {
        tableModel.setRowCount(0); // Clear existing data
        try {
            List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
            for (Enrollment enrollment : enrollments) {
                tableModel.addRow(new Object[]{
                        enrollment.getEnrollmentId(),
                        enrollment.getStudentId(),
                        enrollment.getCourseCode(),
                        enrollment.getEnrollmentDate()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading enrollments: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void displaySelectedEnrollment() {
        int selectedRow = enrollmentTable.getSelectedRow();
        if (selectedRow >= 0) {
            enrollmentIdField.setText(tableModel.getValueAt(selectedRow, 0).toString());
            studentIdField.setText(tableModel.getValueAt(selectedRow, 1).toString());
            courseCodeField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            enrollmentDateField.setText(tableModel.getValueAt(selectedRow, 3).toString());
        }
    }
}