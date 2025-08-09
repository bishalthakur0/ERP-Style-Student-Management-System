# ERP-Style Student Management System

## 1. Overview
The ERP-Style Student Management System is a CRUD-based desktop application inspired by PeopleSoft Campus Solutions. It streamlines student and course data management for educational institutions by providing modules for student records, enrollment, and fee tracking. It also supports CSV-based data migration into Oracle DB and generates analytical reports through SQL queries.

## 2. Goals & Objectives
*   Provide a centralized database for managing student academic and financial information.
*   Reduce manual data entry errors through automated CSV imports.
*   Offer modular, scalable architecture to extend features in the future.
*   Enable quick report generation for administrative decision-making.

## 3. Target Users
*   **Admin Staff** – For student registration, course management, and fee updates.
*   **Finance Department** – For payment tracking and outstanding fee reports.
*   **Academic Coordinators** – For enrollment data and course schedules.

## 4. Functional Requirements
### 4.1 Core Modules
*   **Student Records Management**
    *   Create, read, update, delete (CRUD) student profiles.
    *   Store personal, academic, and contact details.
    *   Assign unique student IDs.
*   **Course Management**
    *   CRUD operations for course details (code, name, credits, department).
    *   Link courses to specific academic terms.
*   **Enrollment Management**
    *   Enroll students into courses.
    *   Track enrollment history.
    *   Validate prerequisites.
*   **Fee Tracking**
    *   Record payment history.
    *   Track pending and overdue fees.
    *   Generate fee receipts.
*   **CSV Data Migration**
    *   Import student and course data from CSV into Oracle DB.
    *   Validate data format before insertion.
    *   Handle duplicates and errors gracefully.
*   **Reporting**
    *   Generate SQL-based reports (e.g., enrolled students per course, fee defaulters).
    *   Export reports in CSV or PDF format.

## 5. Non-Functional Requirements
*   **Performance**: Handle at least 5,000 student records with <2s query response time.
*   **Scalability**: Modular design for adding attendance or grading modules.
*   **Security**: Basic authentication for admin access.
*   **Data Integrity**: Enforce foreign key constraints in Oracle DB.
*   **Usability**: Simple GUI with clear navigation.

## 6. System Architecture
*   **Frontend**: Java Swing (desktop UI).
*   **Backend**: Java with JDBC for database operations.
*   **Database**: Oracle DB (normalized schema with Student, Course, Enrollment, Fees tables).
*   **Data Flow**:
    *   UI → Service Layer → JDBC → Oracle DB
    *   CSV Importer → Data Validator → Database Inserter

## 7. Dependencies
*   JDK 17+
*   Oracle Database 19c
*   JDBC Driver for Oracle
*   Apache Commons CSV (for CSV parsing)

## 8. Assumptions & Constraints
*   Runs on Windows/Linux with JDK installed.
*   Single-user local deployment (multi-user extension possible).
*   Data migration assumes CSV files are in predefined format.