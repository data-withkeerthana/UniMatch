package com.unimatch.dao;

import com.unimatch.model.University;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for University operations
 * Handles fetching, searching and filtering universities from database
 */
public class UniversityDAO {

    // get all universities
    public List<University> getAllUniversities() {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities ORDER BY world_ranking ASC";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();

            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
            System.out.println("Fetched " + universities.size() + " universities");

        } catch (SQLException e) {
            System.out.println("Error fetching universities: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return universities;
    }

    // get university by ID
    public University getUniversityById(int id) {
        String sql = "SELECT * FROM universities WHERE id = ?";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            rs = pst.executeQuery();

            if (rs.next()) {
                return mapResultSetToUniversity(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching university by id: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return null;
    }

    // filter by country
    public List<University> getUniversitiesByCountry(String country) {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities WHERE country = ? ORDER BY world_ranking ASC";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setString(1, country);
            rs = pst.executeQuery();

            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return universities;
    }

    // filter by course (uses LIKE for partial matching)
    public List<University> getUniversitiesByCourse(String course) {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities WHERE courses LIKE ? ORDER BY world_ranking ASC";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + course + "%");
            rs = pst.executeQuery();

            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return universities;
    }

    // search universities by name
    public List<University> searchUniversities(String query) {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities WHERE LOWER(name) LIKE ? ORDER BY world_ranking ASC";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + query.toLowerCase() + "%");
            rs = pst.executeQuery();

            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return universities;
    }

    // get all distinct countries
    public List<String> getAllCountries() {
        List<String> countries = new ArrayList<>();
        String sql = "SELECT DISTINCT country FROM universities ORDER BY country";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();

            while (rs.next()) {
                countries.add(rs.getString("country"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return countries;
    }

    // get all distinct courses from all universities
    public List<String> getAllCourses() {
        List<String> courseSet = new ArrayList<>();
        String sql = "SELECT DISTINCT courses FROM universities";
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();

            // split comma-separated courses and collect unique ones
            java.util.Set<String> uniqueCourses = new java.util.TreeSet<>();
            while (rs.next()) {
                String courses = rs.getString("courses");
                if (courses != null && !courses.isEmpty()) {
                    String[] parts = courses.split(",");
                    for (String course : parts) {
                        uniqueCourses.add(course.trim());
                    }
                }
            }
            courseSet.addAll(uniqueCourses);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pst, rs);
        }
        return courseSet;
    }

    // helper to map ResultSet to University object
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
        uni.setDescription(rs.getString("description"));
        uni.setImageUrl(rs.getString("image_url"));
        return uni;
    }

    // close all resources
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
