package com.unimatch.servlet;

import com.unimatch.dao.UniversityDAO;
import com.unimatch.dao.ShortlistDAO;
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
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private UniversityDAO universityDAO = new UniversityDAO();
    private ShortlistDAO shortlistDAO = new ShortlistDAO();
    private UniversityMatcher matcher = new UniversityMatcher();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Student student = (Student) session.getAttribute("student");
        int studentId = (int) session.getAttribute("studentId");

        // get filter parameters
        String countryFilter = request.getParameter("country");
        String courseFilter = request.getParameter("course");
        String sortBy = request.getParameter("sortBy");

        // get universities based on filters
        List<University> universities;
        if (countryFilter != null && !countryFilter.isEmpty() && !countryFilter.equals("all")) {
            universities = universityDAO.getUniversitiesByCountry(countryFilter);
        } else if (courseFilter != null && !courseFilter.isEmpty() && !courseFilter.equals("all")) {
            universities = universityDAO.getUniversitiesByCourse(courseFilter);
        } else {
            universities = universityDAO.getAllUniversities();
        }

        // run matching algorithm
        List<MatchResult> matchResults = matcher.findTopMatches(student, universities, 50);

        // sort results if sort criteria specified
        if (sortBy != null && !sortBy.isEmpty()) {
            matchResults = matcher.sortResults(matchResults, sortBy);
        }

        // get shortlist count
        int shortlistCount = shortlistDAO.getShortlistCount(studentId);

        // get available countries and courses for filter dropdowns
        List<String> countries = universityDAO.getAllCountries();
        List<String> courses = universityDAO.getAllCourses();

        // set attributes for JSP
        request.setAttribute("matchResults", matchResults);
        request.setAttribute("totalUniversities", universities.size());
        request.setAttribute("shortlistCount", shortlistCount);
        request.setAttribute("countries", countries);
        request.setAttribute("courses", courses);
        request.setAttribute("selectedCountry", countryFilter);
        request.setAttribute("selectedCourse", courseFilter);
        request.setAttribute("selectedSort", sortBy);

        // calculate top match score for display
        double topScore = 0;
        if (!matchResults.isEmpty()) {
            topScore = matchResults.get(0).getOverallScore();
        }
        request.setAttribute("topScore", topScore);

        request.getRequestDispatcher("/jsp/dashboard.jsp").forward(request, response);
    }
}
