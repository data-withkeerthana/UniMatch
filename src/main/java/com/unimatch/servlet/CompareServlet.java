package com.unimatch.servlet;

import com.unimatch.dao.UniversityDAO;
import com.unimatch.model.Student;
import com.unimatch.model.University;
import com.unimatch.model.MatchResult;
import com.unimatch.algorithm.ScoringEngine;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/compare")
public class CompareServlet extends HttpServlet {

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

        Student student = (Student) session.getAttribute("student");
        String idsParam = request.getParameter("ids");

        List<University> universitiesToCompare = new ArrayList<>();
        List<MatchResult> matchResults = new ArrayList<>();

        if (idsParam != null && !idsParam.isEmpty()) {
            String[] ids = idsParam.split(",");
            for (String idStr : ids) {
                try {
                    int id = Integer.parseInt(idStr.trim());
                    University uni = universityDAO.getUniversityById(id);
                    if (uni != null) {
                        universitiesToCompare.add(uni);
                        matchResults.add(scoringEngine.calculateMatch(student, uni));
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid ID for comparison: " + idStr);
                }
            }
        }

        request.setAttribute("universities", universitiesToCompare);
        request.setAttribute("matchResults", matchResults);
        
        request.getRequestDispatcher("/jsp/compare.jsp").forward(request, response);
    }
}
