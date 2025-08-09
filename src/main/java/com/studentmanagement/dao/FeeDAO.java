package com.studentmanagement.dao;

import com.studentmanagement.model.Fee;
import com.studentmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeeDAO {

    public void addFee(Fee fee) throws SQLException {
        String sql = "INSERT INTO Fees (fee_id, student_id, amount, payment_date, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, fee.getFeeId());
            pstmt.setString(2, fee.getStudentId());
            pstmt.setDouble(3, fee.getAmount());
            pstmt.setString(4, fee.getPaymentDate());
            pstmt.setString(5, fee.getStatus());
            pstmt.executeUpdate();
        }
    }

    public Fee getFeeById(String feeId) throws SQLException {
        String sql = "SELECT * FROM Fees WHERE fee_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, feeId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Fee(
                        rs.getString("fee_id"),
                        rs.getString("student_id"),
                        rs.getDouble("amount"),
                        rs.getString("payment_date"),
                        rs.getString("status")
                );
            }
        }
        return null;
    }

    public List<Fee> getAllFees() throws SQLException {
        List<Fee> fees = new ArrayList<>();
        String sql = "SELECT * FROM Fees";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                fees.add(new Fee(
                        rs.getString("fee_id"),
                        rs.getString("student_id"),
                        rs.getDouble("amount"),
                        rs.getString("payment_date"),
                        rs.getString("status")
                ));
            }
        }
        return fees;
    }

    public void updateFee(Fee fee) throws SQLException {
        String sql = "UPDATE Fees SET student_id = ?, amount = ?, payment_date = ?, status = ? WHERE fee_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, fee.getStudentId());
            pstmt.setDouble(2, fee.getAmount());
            pstmt.setString(3, fee.getPaymentDate());
            pstmt.setString(4, fee.getStatus());
            pstmt.setString(5, fee.getFeeId());
            pstmt.executeUpdate();
        }
    }

    public void deleteFee(String feeId) throws SQLException {
        String sql = "DELETE FROM Fees WHERE fee_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, feeId);
            pstmt.executeUpdate();
        }
    }
}