package com.studentmanagement.report;

import com.studentmanagement.util.DatabaseConnection;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReportGenerator {

    private static final Logger LOGGER = Logger.getLogger(ReportGenerator.class.getName());

    public void generateCsvReport(String sqlQuery, String filePath) throws SQLException, IOException {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sqlQuery);
             FileWriter writer = new FileWriter(filePath)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            // Write CSV header
            for (int i = 1; i <= columnCount; i++) {
                writer.append(metaData.getColumnName(i));
                if (i < columnCount) {
                    writer.append(",");
                }
            }
            writer.append("\n");

            // Write CSV data
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    writer.append(rs.getString(i));
                    if (i < columnCount) {
                        writer.append(",");
                    }
                }
                writer.append("\n");
            }
            LOGGER.log(Level.INFO, "CSV report generated successfully at: " + filePath);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error generating CSV report: " + e.getMessage(), e);
            throw e;
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error writing CSV file: " + e.getMessage(), e);
            throw e;
        }
    }

    // Placeholder for PDF report generation (requires a PDF library like iText or Apache PDFBox)
    public void generatePdfReport(String sqlQuery, String filePath) {
        LOGGER.log(Level.INFO, "PDF report generation not yet implemented. SQL Query: " + sqlQuery + ", File Path: " + filePath);
        // TODO: Implement PDF generation using a library like iText or Apache PDFBox
    }
}