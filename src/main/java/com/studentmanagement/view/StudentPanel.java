package com.studentmanagement.view;

import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class StudentPanel extends JPanel {
    private JTextField studentIdField, firstNameField, lastNameField, dobField, emailField, phoneField;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private StudentService studentService;

    public StudentPanel() {
        studentService = new StudentService();
        setLayout(new BorderLayout());

        // Input Form
        JPanel inputPanel = new JPanel(new GridLayout(7, 2));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));

        studentIdField = new JTextField();
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        dobField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        inputPanel.add(new JLabel("Student ID:"));
        inputPanel.add(studentIdField);
        inputPanel.add(new JLabel("First Name:"));
        inputPanel.add(firstNameField);
        inputPanel.add(new JLabel("Last Name:"));
        inputPanel.add(lastNameField);
        inputPanel.add(new JLabel("Date of Birth (YYYY-MM-DD):"));
        inputPanel.add(dobField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);
        inputPanel.add(new JLabel("Phone Number:"));
        inputPanel.add(phoneField);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Student");
        updateButton = new JButton("Update Student");
        deleteButton = new JButton("Delete Student");
        clearButton = new JButton("Clear Fields");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Table
        String[] columnNames = {"Student ID", "First Name", "Last Name", "Date of Birth", "Email", "Phone Number"};
        tableModel = new DefaultTableModel(columnNames, 0);
        studentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        add(scrollPane, BorderLayout.CENTER);

        // Add Listeners
        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        clearButton.addActionListener(e -> clearFields());
        studentTable.getSelectionModel().addListSelectionListener(e -> displaySelectedStudent());

        loadStudents();
    }

    private void addStudent() {
        Student student = new Student(
                studentIdField.getText(),
                firstNameField.getText(),
                lastNameField.getText(),
                dobField.getText(),
                emailField.getText(),
                phoneField.getText()
        );
        try {
            studentService.addStudent(student);
            JOptionPane.showMessageDialog(this, "Student added successfully!");
            loadStudents();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateStudent() {
        Student student = new Student(
                studentIdField.getText(),
                firstNameField.getText(),
                lastNameField.getText(),
                dobField.getText(),
                emailField.getText(),
                phoneField.getText()
        );
        try {
            studentService.updateStudent(student);
            JOptionPane.showMessageDialog(this, "Student updated successfully!");
            loadStudents();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void deleteStudent() {
        String studentId = studentIdField.getText();
        if (studentId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                studentService.deleteStudent(studentId);
                JOptionPane.showMessageDialog(this, "Student deleted successfully!");
                loadStudents();
                clearFields();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error deleting student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void clearFields() {
        studentIdField.setText("");
        firstNameField.setText("");
        lastNameField.setText("");
        dobField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }

    private void loadStudents() {
        tableModel.setRowCount(0); // Clear existing data
        try {
            List<Student> students = studentService.getAllStudents();
            for (Student student : students) {
                tableModel.addRow(new Object[]{
                        student.getStudentId(),
                        student.getFirstName(),
                        student.getLastName(),
                        student.getDateOfBirth(),
                        student.getEmail(),
                        student.getPhoneNumber()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading students: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void displaySelectedStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow >= 0) {
            studentIdField.setText(tableModel.getValueAt(selectedRow, 0).toString());
            firstNameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
            lastNameField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            dobField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            emailField.setText(tableModel.getValueAt(selectedRow, 4).toString());
            phoneField.setText(tableModel.getValueAt(selectedRow, 5).toString());
        }
    }
}