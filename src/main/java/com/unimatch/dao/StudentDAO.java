package com.unimatch.dao;

import com.unimatch.model.Student;
import java.sql.*;

/**
 * Data Access Object for Student operations
 * Handles all database CRUD operations for students table
 */
public class StudentDAO {

    // register a new student
    public boolean registerStudent(Student student) {
        String sql = "INSERT INTO students (name, email, password) VALUES (?, ?, ?)";
        Connection conn = null;
        PreparedStatement pst = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setString(1, student.getName());
            pst.setString(2, student.getEmail());
            pst.setString(3, student.getPassword());

            int rows = pst.executeUpdate();
            System.out.println("Student registered: " + student.getEmail());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error registering student: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pst, null);
        }
    }

    // get student by email (used for login)
    public Student getStudentByEmail(String email) {
        String sql = "SELECT * FROM students WHERE email = ?";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setString(1, email);
            rs = pst.executeQuery();

            if (rs.next()) {
                return mapResultSetToStudent(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching student by email: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return null;
    }

    // get student by ID
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            rs = pst.executeQuery();

            if (rs.next()) {
                return mapResultSetToStudent(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching student by id: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return null;
    }

    // update student profile
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET gpa=?, gre_score=?, gmat_score=?, ielts_score=?, " +
                     "toefl_score=?, budget=?, preferred_country=?, preferred_course=?, " +
                     "work_experience=? WHERE id=?";
        Connection conn = null;
        PreparedStatement pst = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setDouble(1, student.getGpa());
            pst.setInt(2, student.getGreScore());
            pst.setInt(3, student.getGmatScore());
            pst.setDouble(4, student.getIeltsScore());
            pst.setInt(5, student.getToeflScore());
            pst.setInt(6, student.getBudget());
            pst.setString(7, student.getPreferredCountry());
            pst.setString(8, student.getPreferredCourse());
            pst.setInt(9, student.getWorkExperience());
            pst.setInt(10, student.getId());

            int rows = pst.executeUpdate();
            System.out.println("Student profile updated: " + student.getName());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error updating student: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pst, null);
        }
    }

    // check if email already exists
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM students WHERE email = ?";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setString(1, email);
            rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return false;
    }

    // helper method to map ResultSet to Student object
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setId(rs.getInt("id"));
        student.setName(rs.getString("name"));
        student.setEmail(rs.getString("email"));
        student.setPassword(rs.getString("password"));
        student.setGpa(rs.getDouble("gpa"));
        student.setGreScore(rs.getInt("gre_score"));
        student.setGmatScore(rs.getInt("gmat_score"));
        student.setIeltsScore(rs.getDouble("ielts_score"));
        student.setToeflScore(rs.getInt("toefl_score"));
        student.setBudget(rs.getInt("budget"));
        student.setPreferredCountry(rs.getString("preferred_country"));
        student.setPreferredCourse(rs.getString("preferred_course"));
        student.setWorkExperience(rs.getInt("work_experience"));
        student.setCreatedAt(rs.getString("created_at"));
        return student;
    }

    // close all resources properly
    private void closeResources(Connection conn, PreparedStatement pst, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
