package com.studentmanagement.view;

import com.studentmanagement.model.Fee;
import com.studentmanagement.service.FeeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class FeePanel extends JPanel {
    private JTextField feeIdField, studentIdField, amountField, paymentDateField, statusField;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JTable feeTable;
    private DefaultTableModel tableModel;
    private FeeService feeService;

    public FeePanel() {
        feeService = new FeeService();
        setLayout(new BorderLayout());

        // Input Form
        JPanel inputPanel = new JPanel(new GridLayout(6, 2));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Fee Information"));

        feeIdField = new JTextField();
        studentIdField = new JTextField();
        amountField = new JTextField();
        paymentDateField = new JTextField();
        statusField = new JTextField();

        inputPanel.add(new JLabel("Fee ID:"));
        inputPanel.add(feeIdField);
        inputPanel.add(new JLabel("Student ID:"));
        inputPanel.add(studentIdField);
        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);
        inputPanel.add(new JLabel("Payment Date (YYYY-MM-DD):"));
        inputPanel.add(paymentDateField);
        inputPanel.add(new JLabel("Status (Paid/Pending/Overdue):"));
        inputPanel.add(statusField);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Fee");
        updateButton = new JButton("Update Fee");
        deleteButton = new JButton("Delete Fee");
        clearButton = new JButton("Clear Fields");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Table
        String[] columnNames = {"Fee ID", "Student ID", "Amount", "Payment Date", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        feeTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(feeTable);
        add(scrollPane, BorderLayout.CENTER);

        // Add Listeners
        addButton.addActionListener(e -> addFee());
        updateButton.addActionListener(e -> updateFee());
        deleteButton.addActionListener(e -> deleteFee());
        clearButton.addActionListener(e -> clearFields());
        feeTable.getSelectionModel().addListSelectionListener(e -> displaySelectedFee());

        loadFees();
    }

    private void addFee() {
        try {
            Fee fee = new Fee(
                    feeIdField.getText(),
                    studentIdField.getText(),
                    Double.parseDouble(amountField.getText()),
                    paymentDateField.getText(),
                    statusField.getText()
            );
            feeService.addFee(fee);
            JOptionPane.showMessageDialog(this, "Fee added successfully!");
            loadFees();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding fee: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateFee() {
        try {
            Fee fee = new Fee(
                    feeIdField.getText(),
                    studentIdField.getText(),
                    Double.parseDouble(amountField.getText()),
                    paymentDateField.getText(),
                    statusField.getText()
            );
            feeService.updateFee(fee);
            JOptionPane.showMessageDialog(this, "Fee updated successfully!");
            loadFees();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating fee: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void deleteFee() {
        String feeId = feeIdField.getText();
        if (feeId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a fee to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this fee?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                feeService.deleteFee(feeId);
                JOptionPane.showMessageDialog(this, "Fee deleted successfully!");
                loadFees();
                clearFields();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error deleting fee: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void clearFields() {
        feeIdField.setText("");
        studentIdField.setText("");
        amountField.setText("");
        paymentDateField.setText("");
        statusField.setText("");
    }

    private void loadFees() {
        tableModel.setRowCount(0); // Clear existing data
        try {
            List<Fee> fees = feeService.getAllFees();
            for (Fee fee : fees) {
                tableModel.addRow(new Object[]{
                        fee.getFeeId(),
                        fee.getStudentId(),
                        fee.getAmount(),
                        fee.getPaymentDate(),
                        fee.getStatus()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading fees: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void displaySelectedFee() {
        int selectedRow = feeTable.getSelectedRow();
        if (selectedRow >= 0) {
            feeIdField.setText(tableModel.getValueAt(selectedRow, 0).toString());
            studentIdField.setText(tableModel.getValueAt(selectedRow, 1).toString());
            amountField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            paymentDateField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            statusField.setText(tableModel.getValueAt(selectedRow, 4).toString());
        }
    }
}