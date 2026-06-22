package com.unimatch.servlet;

import com.unimatch.dao.UniversityDAO;
import com.unimatch.model.Student;
import com.unimatch.model.University;
import com.unimatch.model.MatchResult;
import com.unimatch.algorithm.UniversityMatcher;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/match")
public class MatchServlet extends HttpServlet {

    private UniversityDAO universityDAO = new UniversityDAO();
    private UniversityMatcher matcher = new UniversityMatcher();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            response.setStatus(401);
            response.getWriter().write("{\"error\":\"Not logged in\"}");
            return;
        }

        Student student = (Student) session.getAttribute("student");

        // get filter params
        String country = request.getParameter("country");
        String course = request.getParameter("course");
        String sortBy = request.getParameter("sortBy");

        // get universities
        List<University> universities;
        if (country != null && !country.isEmpty() && !country.equals("all")) {
            universities = universityDAO.getUniversitiesByCountry(country);
        } else if (course != null && !course.isEmpty() && !course.equals("all")) {
            universities = universityDAO.getUniversitiesByCourse(course);
        } else {
            universities = universityDAO.getAllUniversities();
        }

        // run matching
        List<MatchResult> results = matcher.findTopMatches(student, universities, 50);

        // sort if needed
        if (sortBy != null && !sortBy.isEmpty()) {
            results = matcher.sortResults(results, sortBy);
        }

        // build JSON response manually (fresher approach - using StringBuilder)
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        StringBuilder json = new StringBuilder();
        json.append("[");

        for (int i = 0; i < results.size(); i++) {
            MatchResult mr = results.get(i);
            University uni = mr.getUniversity();

            json.append("{");
            json.append("\"universityId\":").append(uni.getId()).append(",");
            json.append("\"universityName\":\"").append(escapeJson(uni.getName())).append("\",");
            json.append("\"country\":\"").append(escapeJson(uni.getCountry())).append("\",");
            json.append("\"city\":\"").append(escapeJson(uni.getCity())).append("\",");
            json.append("\"ranking\":").append(uni.getWorldRanking()).append(",");
            json.append("\"tuition\":").append(uni.getTuitionFee()).append(",");
            json.append("\"acceptanceRate\":").append(uni.getAcceptanceRate()).append(",");
            json.append("\"gpaRequired\":").append(uni.getGpaRequirement()).append(",");
            json.append("\"overallScore\":").append(mr.getOverallScore()).append(",");
            json.append("\"gpaScore\":").append(mr.getGpaScore()).append(",");
            json.append("\"testScore\":").append(mr.getTestScore()).append(",");
            json.append("\"budgetScore\":").append(mr.getBudgetScore()).append(",");
            json.append("\"preferenceScore\":").append(mr.getPreferenceScore()).append(",");
            json.append("\"scholarshipAvailable\":").append(uni.isScholarshipAvailable()).append(",");
            json.append("\"courses\":\"").append(escapeJson(uni.getCourses())).append("\"");
            json.append("}");

            if (i < results.size() - 1) {
                json.append(",");
            }
        }

        json.append("]");
        out.write(json.toString());
    }

    // helper to escape special characters in JSON strings
    private String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r");
    }
}
