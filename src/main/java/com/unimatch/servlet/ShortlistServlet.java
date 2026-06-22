package com.unimatch.servlet;

import com.unimatch.dao.ShortlistDAO;
import com.unimatch.dao.UniversityDAO;
import com.unimatch.model.University;
import com.unimatch.model.Student;
import com.unimatch.model.MatchResult;
import com.unimatch.algorithm.ScoringEngine;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/shortlist")
public class ShortlistServlet extends HttpServlet {

    private ShortlistDAO shortlistDAO = new ShortlistDAO();
    private UniversityDAO universityDAO = new UniversityDAO();
    private ScoringEngine scoringEngine = new ScoringEngine();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int studentId = (int) session.getAttribute("studentId");
        Student student = (Student) session.getAttribute("student");

        // get shortlisted universities
        List<University> shortlisted = shortlistDAO.getShortlistedUniversities(studentId);

        request.setAttribute("shortlistedUniversities", shortlisted);
        request.setAttribute("shortlistCount", shortlisted.size());

        request.getRequestDispatcher("/jsp/shortlist.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            response.setStatus(401);
            response.getWriter().write("{\"success\":false,\"message\":\"Not logged in\"}");
            return;
        }

        int studentId = (int) session.getAttribute("studentId");
        String action = request.getParameter("action");
        String universityIdStr = request.getParameter("universityId");

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        if (universityIdStr == null || universityIdStr.isEmpty()) {
            out.write("{\"success\":false,\"message\":\"University ID is required\"}");
            return;
        }

        int universityId = Integer.parseInt(universityIdStr);
        boolean success = false;
        String message = "";

        if ("add".equals(action)) {
            // check if already shortlisted
            if (shortlistDAO.isShortlisted(studentId, universityId)) {
                message = "Already in your shortlist!";
                success = false;
            } else {
                String notes = request.getParameter("notes");
                success = shortlistDAO.addToShortlist(studentId, universityId, notes != null ? notes : "");
                message = success ? "Added to shortlist!" : "Failed to add to shortlist";
            }
        } else if ("remove".equals(action)) {
            success = shortlistDAO.removeFromShortlist(studentId, universityId);
            message = success ? "Removed from shortlist" : "Failed to remove";
        } else if ("updateNotes".equals(action)) {
            String notes = request.getParameter("notes");
            success = shortlistDAO.updateNotes(studentId, universityId, notes != null ? notes : "");
            message = success ? "Notes updated!" : "Failed to update notes";
        } else {
            message = "Invalid action";
        }

        out.write("{\"success\":" + success + ",\"message\":\"" + message + "\"}");
    }
}
