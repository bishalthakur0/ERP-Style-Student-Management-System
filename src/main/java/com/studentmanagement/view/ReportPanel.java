package com.studentmanagement.view;

import com.studentmanagement.report.ReportGenerator;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

public class ReportPanel extends JPanel {
    private JTextField queryField;
    private JButton generateCsvButton;
    private ReportGenerator reportGenerator;

    public ReportPanel() {
        reportGenerator = new ReportGenerator();
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Generate Reports"));

        queryField = new JTextField("SELECT * FROM STUDENTS");
        inputPanel.add(new JLabel("SQL Query for CSV Report:"), BorderLayout.NORTH);
        inputPanel.add(queryField, BorderLayout.CENTER);

        generateCsvButton = new JButton("Generate CSV Report");
        inputPanel.add(generateCsvButton, BorderLayout.SOUTH);

        add(inputPanel, BorderLayout.NORTH);

        generateCsvButton.addActionListener(e -> generateCsvReport());
    }

    private void generateCsvReport() {
        String query = queryField.getText();
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save CSV Report");
        fileChooser.setSelectedFile(new File("report.csv"));
        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try {
                reportGenerator.generateCsvReport(query, fileToSave.getAbsolutePath());
                JOptionPane.showMessageDialog(this, "CSV Report generated successfully at: " + fileToSave.getAbsolutePath());
            } catch (SQLException | IOException ex) {
                JOptionPane.showMessageDialog(this, "Error generating CSV report: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }
}