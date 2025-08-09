package com.studentmanagement.model;

public class Fee {
    private String feeId;
    private String studentId;
    private double amount;
    private String paymentDate;
    private String status; // e.g., Paid, Pending, Overdue

    // Constructors
    public Fee() {
    }

    public Fee(String feeId, String studentId, double amount, String paymentDate, String status) {
        this.feeId = feeId;
        this.studentId = studentId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.status = status;
    }

    // Getters and Setters
    public String getFeeId() {
        return feeId;
    }

    public void setFeeId(String feeId) {
        this.feeId = feeId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Fee{" +
               "feeId='" + feeId + '\'' +
               ", studentId='" + studentId + '\'' +
               ", amount=" + amount +
               ", paymentDate='" + paymentDate + '\'' +
               ", status='" + status + '\'' +
               '}';
    }
}