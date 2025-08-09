package com.studentmanagement.service;

import com.studentmanagement.dao.FeeDAO;
import com.studentmanagement.model.Fee;

import java.sql.SQLException;
import java.util.List;

public class FeeService {
    private FeeDAO feeDAO;

    public FeeService() {
        this.feeDAO = new FeeDAO();
    }

    public void addFee(Fee fee) throws SQLException {
        // Add business logic/validation before adding fee
        feeDAO.addFee(fee);
    }

    public Fee getFeeById(String feeId) throws SQLException {
        return feeDAO.getFeeById(feeId);
    }

    public List<Fee> getAllFees() throws SQLException {
        return feeDAO.getAllFees();
    }

    public void updateFee(Fee fee) throws SQLException {
        // Add business logic/validation before updating fee
        feeDAO.updateFee(fee);
    }

    public void deleteFee(String feeId) throws SQLException {
        // Add business logic/validation before deleting fee
        feeDAO.deleteFee(feeId);
    }
}