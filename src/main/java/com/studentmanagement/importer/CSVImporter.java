package com.studentmanagement.importer;

import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.dao.CourseDAO;
import com.studentmanagement.model.Student;
import com.studentmanagement.model.Course;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CSVImporter {

    private static final Logger LOGGER = Logger.getLogger(CSVImporter.class.getName());

    public void importStudents(String filePath) throws IOException, SQLException {
        StudentDAO studentDAO = new StudentDAO();
        try (Reader reader = new FileReader(filePath);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim())) {

            for (CSVRecord csvRecord : csvParser) {
                try {
                    String studentId = csvRecord.get("student_id");
                    String firstName = csvRecord.get("first_name");
                    String lastName = csvRecord.get("last_name");
                    String dateOfBirth = csvRecord.get("date_of_birth");
                    String email = csvRecord.get("email");
                    String phoneNumber = csvRecord.get("phone_number");

                    Student student = new Student(studentId, firstName, lastName, dateOfBirth, email, phoneNumber);
                    studentDAO.addStudent(student);
                    LOGGER.log(Level.INFO, "Successfully imported student: " + studentId);
                } catch (IllegalArgumentException e) {
                    LOGGER.log(Level.WARNING, "Skipping row due to missing or invalid column: " + csvRecord.toString(), e);
                } catch (SQLException e) {
                    // Handle duplicate entry or other DB errors
                    if (e.getSQLState().startsWith("23")) { // SQLState for integrity constraint violation
                        LOGGER.log(Level.WARNING, "Duplicate student ID or other data integrity issue for row: " + csvRecord.toString(), e);
                    } else {
                        LOGGER.log(Level.SEVERE, "Database error importing student for row: " + csvRecord.toString(), e);
                        throw e; // Re-throw for broader error handling
                    }
                }
            }
        }
    }

    public void importCourses(String filePath) throws IOException, SQLException {
        CourseDAO courseDAO = new CourseDAO();
        try (Reader reader = new FileReader(filePath);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim())) {

            for (CSVRecord csvRecord : csvParser) {
                try {
                    String courseCode = csvRecord.get("course_code");
                    String courseName = csvRecord.get("course_name");
                    int credits = Integer.parseInt(csvRecord.get("credits"));
                    String department = csvRecord.get("department");
                    String academicTerm = csvRecord.get("academic_term");

                    Course course = new Course(courseCode, courseName, credits, department, academicTerm);
                    courseDAO.addCourse(course);
                    LOGGER.log(Level.INFO, "Successfully imported course: " + courseCode);
                } catch (NumberFormatException e) {
                    LOGGER.log(Level.WARNING, "Skipping row due to invalid number format: " + csvRecord.toString(), e);
                } catch (IllegalArgumentException e) {
                    LOGGER.log(Level.WARNING, "Skipping row due to missing, invalid column or number format: " + csvRecord.toString(), e);
                } catch (SQLException e) {
                    // Handle duplicate entry or other DB errors
                    if (e.getSQLState().startsWith("23")) { // SQLState for integrity constraint violation
                        LOGGER.log(Level.WARNING, "Duplicate course code or other data integrity issue for row: " + csvRecord.toString(), e);
                    } else {
                        LOGGER.log(Level.SEVERE, "Database error importing course for row: " + csvRecord.toString(), e);
                        throw e; // Re-throw for broader error handling
                    }
                }
            }
        }
    }
}