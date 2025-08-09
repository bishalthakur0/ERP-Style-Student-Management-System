package com.studentmanagement.view;

import com.studentmanagement.importer.CSVImporter;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

public class CSVImportPanel extends JPanel {
    private JTextField studentCsvPathField, courseCsvPathField;
    private JButton browseStudentButton, importStudentButton;
    private JButton browseCourseButton, importCourseButton;
    private CSVImporter csvImporter;

    public CSVImportPanel() {
        csvImporter = new CSVImporter();
        setLayout(new GridLayout(4, 3, 10, 10));
        setBorder(BorderFactory.createTitledBorder("CSV Data Import"));

        // Student Import
        add(new JLabel("Student CSV File:"));
        studentCsvPathField = new JTextField();
        studentCsvPathField.setEditable(false);
        add(studentCsvPathField);
        browseStudentButton = new JButton("Browse");
        add(browseStudentButton);
        importStudentButton = new JButton("Import Students");
        add(importStudentButton);

        // Course Import
        add(new JLabel("Course CSV File:"));
        courseCsvPathField = new JTextField();
        courseCsvPathField.setEditable(false);
        add(courseCsvPathField);
        browseCourseButton = new JButton("Browse");
        add(browseCourseButton);
        importCourseButton = new JButton("Import Courses");
        add(importCourseButton);

        // Add Listeners
        browseStudentButton.addActionListener(e -> browseFile(studentCsvPathField));
        importStudentButton.addActionListener(e -> importStudents());
        browseCourseButton.addActionListener(e -> browseFile(courseCsvPathField));
        importCourseButton.addActionListener(e -> importCourses());
    }

    private void browseFile(JTextField pathField) {
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            pathField.setText(fileChooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void importStudents() {
        String filePath = studentCsvPathField.getText();
        if (filePath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a student CSV file.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            csvImporter.importStudents(filePath);
            JOptionPane.showMessageDialog(this, "Students imported successfully!");
        } catch (IOException | SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error importing students: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void importCourses() {
        String filePath = courseCsvPathField.getText();
        if (filePath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a course CSV file.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            csvImporter.importCourses(filePath);
            JOptionPane.showMessageDialog(this, "Courses imported successfully!");
        } catch (IOException | SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error importing courses: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}