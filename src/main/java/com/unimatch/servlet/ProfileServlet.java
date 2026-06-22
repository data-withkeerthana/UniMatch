package com.unimatch.servlet;

import com.unimatch.dao.StudentDAO;
import com.unimatch.dao.UniversityDAO;
import com.unimatch.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private StudentDAO studentDAO = new StudentDAO();
    private UniversityDAO universityDAO = new UniversityDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // refresh student data from DB
        int studentId = (int) session.getAttribute("studentId");
        Student student = studentDAO.getStudentById(studentId);
        session.setAttribute("student", student);

        // get countries and courses for dropdowns
        List<String> countries = universityDAO.getAllCountries();
        List<String> courses = universityDAO.getAllCourses();

        request.setAttribute("student", student);
        request.setAttribute("countries", countries);
        request.setAttribute("courses", courses);

        request.getRequestDispatcher("/jsp/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Student student = (Student) session.getAttribute("student");

        // get form values and update student
        try {
            String gpaStr = request.getParameter("gpa");
            if (gpaStr != null && !gpaStr.isEmpty()) {
                student.setGpa(Double.parseDouble(gpaStr));
            }

            String greStr = request.getParameter("greScore");
            if (greStr != null && !greStr.isEmpty()) {
                student.setGreScore(Integer.parseInt(greStr));
            }

            String gmatStr = request.getParameter("gmatScore");
            if (gmatStr != null && !gmatStr.isEmpty()) {
                student.setGmatScore(Integer.parseInt(gmatStr));
            }

            String ieltsStr = request.getParameter("ieltsScore");
            if (ieltsStr != null && !ieltsStr.isEmpty()) {
                student.setIeltsScore(Double.parseDouble(ieltsStr));
            }

            String toeflStr = request.getParameter("toeflScore");
            if (toeflStr != null && !toeflStr.isEmpty()) {
                student.setToeflScore(Integer.parseInt(toeflStr));
            }

            String budgetStr = request.getParameter("budget");
            if (budgetStr != null && !budgetStr.isEmpty()) {
                student.setBudget(Integer.parseInt(budgetStr));
            }

            String country = request.getParameter("preferredCountry");
            if (country != null) {
                student.setPreferredCountry(country);
            }

            String course = request.getParameter("preferredCourse");
            if (course != null) {
                student.setPreferredCourse(course);
            }

            String workExpStr = request.getParameter("workExperience");
            if (workExpStr != null && !workExpStr.isEmpty()) {
                student.setWorkExperience(Integer.parseInt(workExpStr));
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid number format in profile update");
            request.setAttribute("error", "Please enter valid numbers!");
            doGet(request, response);
            return;
        }

        // update in database
        boolean success = studentDAO.updateStudent(student);

        if (success) {
            session.setAttribute("student", student);
            request.setAttribute("success", "Profile updated successfully!");
            System.out.println("Profile updated for: " + student.getName());
        } else {
            request.setAttribute("error", "Failed to update profile. Please try again.");
        }

        doGet(request, response);
    }
}
