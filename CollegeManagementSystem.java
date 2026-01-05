package com.learnJDBC;

import java.sql.*;
import java.util.Scanner;

public class CollegeManagementSystem {
    private static final String URL = "jdbc:mysql://localhost:3306/college";
    private static final String USER = "root";
    private static final String PASSWORD = "sahasra";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

        	while (true) {
        	    System.out.println("\n===== College Management System =====");
        	    System.out.println("1. View Students");
        	    System.out.println("2. View Faculty");
        	    System.out.println("3. View Courses");
        	    System.out.println("4. Add Student");
        	    System.out.println("5. Add Exam");
        	    System.out.println("6. Add Result");
        	    System.out.println("7. View Exams");
        	    System.out.println("8. View Results");
        	    System.out.println("9. Exit");
        	    System.out.print("Enter choice: ");
        	    int choice = scanner.nextInt();
        	    scanner.nextLine(); // consume newline

        	    switch (choice) {
        	        case 1 -> viewStudents(conn);
        	        case 2 -> viewFaculty(conn);
        	        case 3 -> viewCourses(conn);
        	        case 4 -> addStudent(conn, scanner);
        	        case 5 -> addExam(conn, scanner);
        	        case 6 -> addResult(conn, scanner);
        	        case 7 -> viewExams(conn);
        	        case 8 -> viewResults(conn);
        	        case 9 -> {
        	            System.out.println("Exiting...");
        	            return;
        	        }
        	        default -> System.out.println("Invalid choice! Please try again.");
        	    }
        	} 
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===== VIEW METHODS =====
    private static void viewStudents(Connection conn) throws SQLException {
        String query = "SELECT * FROM students";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            System.out.println("\nID | Name | DOB | Department | Email");
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s | %s%n",
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getDate("dob"),
                        rs.getString("department"),
                        rs.getString("email"));
            }
        }
    }

    private static void viewFaculty(Connection conn) throws SQLException {
        String query = "SELECT * FROM faculty";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            System.out.println("\nID | Name | Department | Email");
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s%n",
                        rs.getInt("faculty_id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("email"));
            }
        }
    }

    private static void viewCourses(Connection conn) throws SQLException {
        String query = "SELECT * FROM courses";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            System.out.println("\nID | Course Name | Department");
            while (rs.next()) {
                System.out.printf("%d | %s | %s%n",
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getString("department"));
            }
        }
    }

    private static void viewExams(Connection conn) throws SQLException {
        String query = "SELECT e.exam_id, c.course_name, e.exam_date " +
                       "FROM exams e JOIN courses c ON e.course_id = c.course_id";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            System.out.println("\nExam ID | Course Name | Exam Date");
            while (rs.next()) {
                System.out.printf("%d | %s | %s%n",
                        rs.getInt("exam_id"),
                        rs.getString("course_name"),
                        rs.getDate("exam_date"));
            }
        }
    }

    private static void viewResults(Connection conn) throws SQLException {
        String query = """
                SELECT r.result_id, s.name AS student_name, c.course_name, r.marks
                FROM results r
                JOIN students s ON r.student_id = s.student_id
                JOIN exams e ON r.exam_id = e.exam_id
                JOIN courses c ON e.course_id = c.course_id
                """;
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            System.out.println("\nResult ID | Student Name | Course Name | Marks");
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %d%n",
                        rs.getInt("result_id"),
                        rs.getString("student_name"),
                        rs.getString("course_name"),
                        rs.getInt("marks"));
            }
        }
    }

    // ===== ADD METHODS =====
    private static void addStudent(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
        String dob = scanner.nextLine();
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        String query = "INSERT INTO students (student_id, name, dob, department, email) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setDate(3, Date.valueOf(dob));
            pstmt.setString(4, dept);
            pstmt.setString(5, email);
            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Student added successfully!" : "Failed to add student.");
        }
    }

    private static void addExam(Connection conn, Scanner scanner) throws SQLException {
        System.out.println("\nAvailable Courses:");
        viewCourses(conn);

        System.out.print("\nEnter Exam ID: ");
        int examId = scanner.nextInt();
        System.out.print("Enter Course ID: ");
        int courseId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Exam Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        String query = "INSERT INTO exams (exam_id, course_id, exam_date) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, examId);
            pstmt.setInt(2, courseId);
            pstmt.setDate(3, Date.valueOf(date));
            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Exam added successfully!" : "Failed to add exam.");
        }
    }

    private static void addResult(Connection conn, Scanner scanner) throws SQLException {
        System.out.println("\nAvailable Students:");
        viewStudents(conn);
        System.out.println("\nAvailable Exams:");
        viewExams(conn);

        System.out.print("\nEnter Result ID: ");
        int resultId = scanner.nextInt();
        System.out.print("Enter Student ID: ");
        int studentId = scanner.nextInt();
        System.out.print("Enter Exam ID: ");
        int examId = scanner.nextInt();
        System.out.print("Enter Marks: ");
        int marks = scanner.nextInt();

        String query = "INSERT INTO results (result_id, student_id, exam_id, marks) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, resultId);
            pstmt.setInt(2, studentId);
            pstmt.setInt(3, examId);
            pstmt.setInt(4, marks);
            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Result added successfully!" : "Failed to add result.");
        }
    }
}
