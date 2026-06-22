package com.unimatch.dao;

import com.unimatch.model.University;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Shortlist operations
 * Manages student's shortlisted universities
 */
public class ShortlistDAO {

    // add university to student's shortlist
    public boolean addToShortlist(int studentId, int universityId, String notes) {
        String sql = "INSERT INTO shortlists (student_id, university_id, notes) VALUES (?, ?, ?)";
        Connection conn = null;
        PreparedStatement pst = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, universityId);
            pst.setString(3, notes != null ? notes : "");

            int rows = pst.executeUpdate();
            System.out.println("Added to shortlist: student=" + studentId + ", uni=" + universityId);
            return rows > 0;

        } catch (SQLException e) {
            // might fail if already shortlisted (unique constraint)
            System.out.println("Error adding to shortlist: " + e.getMessage());
            return false;
        } finally {
            closeResources(conn, pst, null);
        }
    }

    // remove from shortlist
    public boolean removeFromShortlist(int studentId, int universityId) {
        String sql = "DELETE FROM shortlists WHERE student_id = ? AND university_id = ?";
        Connection conn = null;
        PreparedStatement pst = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, universityId);

            int rows = pst.executeUpdate();
            System.out.println("Removed from shortlist: student=" + studentId + ", uni=" + universityId);
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pst, null);
        }
    }

    // get all shortlisted universities for a student
    public List<University> getShortlistedUniversities(int studentId) {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT u.*, s.notes FROM universities u " +
                     "INNER JOIN shortlists s ON u.id = s.university_id " +
                     "WHERE s.student_id = ? ORDER BY s.created_at DESC";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            rs = pst.executeQuery();

            while (rs.next()) {
                University uni = mapResultSetToUniversity(rs);
                // store notes in description temporarily (hacky but works for now)
                // TODO: create a separate ShortlistEntry model later
                String notes = rs.getString("notes");
                if (notes != null && !notes.isEmpty()) {
                    uni.setDescription(notes);
                }
                universities.add(uni);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching shortlist: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return universities;
    }

    // check if a university is already shortlisted
    public boolean isShortlisted(int studentId, int universityId) {
        String sql = "SELECT COUNT(*) FROM shortlists WHERE student_id = ? AND university_id = ?";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, universityId);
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

    // update notes for a shortlisted university
    public boolean updateNotes(int studentId, int universityId, String notes) {
        String sql = "UPDATE shortlists SET notes = ? WHERE student_id = ? AND university_id = ?";
        Connection conn = null;
        PreparedStatement pst = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setString(1, notes);
            pst.setInt(2, studentId);
            pst.setInt(3, universityId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pst, null);
        }
    }

    // get count of shortlisted universities
    public int getShortlistCount(int studentId) {
        String sql = "SELECT COUNT(*) FROM shortlists WHERE student_id = ?";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return 0;
    }

    // get notes for a specific shortlisted university
    public String getNotes(int studentId, int universityId) {
        String sql = "SELECT notes FROM shortlists WHERE student_id = ? AND university_id = ?";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, universityId);
            rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getString("notes");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return "";
    }

    // helper to map ResultSet to University
    private University mapResultSetToUniversity(ResultSet rs) throws SQLException {
        University uni = new University();
        uni.setId(rs.getInt("id"));
        uni.setName(rs.getString("name"));
        uni.setCountry(rs.getString("country"));
        uni.setCity(rs.getString("city"));
        uni.setWorldRanking(rs.getInt("world_ranking"));
        uni.setGpaRequirement(rs.getDouble("gpa_requirement"));
        uni.setGreRequirement(rs.getInt("gre_requirement"));
        uni.setIeltsRequirement(rs.getDouble("ielts_requirement"));
        uni.setToeflRequirement(rs.getInt("toefl_requirement"));
        uni.setTuitionFee(rs.getInt("tuition_fee"));
        uni.setAcceptanceRate(rs.getDouble("acceptance_rate"));
        uni.setCourses(rs.getString("courses"));
        uni.setScholarshipAvailable(rs.getBoolean("scholarship_available"));
        uni.setImageUrl(rs.getString("image_url"));
        return uni;
    }

    // close resources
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
