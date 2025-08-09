package com.studentmanagement.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("ERP-Style Student Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        JTabbedPane tabbedPane = new JTabbedPane();

        // Create panels for each module
        StudentPanel studentPanel = new StudentPanel();
        CoursePanel coursePanel = new CoursePanel();
        EnrollmentPanel enrollmentPanel = new EnrollmentPanel();
        FeePanel feePanel = new FeePanel();
        ReportPanel reportPanel = new ReportPanel();
        CSVImportPanel csvImportPanel = new CSVImportPanel();

        // Add panels to tabbed pane
        tabbedPane.addTab("Students", studentPanel);
        tabbedPane.addTab("Courses", coursePanel);
        tabbedPane.addTab("Enrollments", enrollmentPanel);
        tabbedPane.addTab("Fees", feePanel);
        tabbedPane.addTab("Reports", reportPanel);
        tabbedPane.addTab("CSV Import", csvImportPanel);

        add(tabbedPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Ensure GUI updates are done on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}