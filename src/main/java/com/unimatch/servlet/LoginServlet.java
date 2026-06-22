package com.unimatch.servlet;

import com.unimatch.dao.StudentDAO;
import com.unimatch.model.Student;
import com.unimatch.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // validate inputs
        if (email == null || email.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Please enter both email and password!");
            request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
            return;
        }

        // get student by email
        Student student = studentDAO.getStudentByEmail(email.trim());

        if (student == null) {
            request.setAttribute("error", "No account found with this email!");
            request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
            return;
        }

        // verify password
        if (!PasswordUtil.verifyPassword(password, student.getPassword())) {
            request.setAttribute("error", "Incorrect password! Please try again.");
            request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
            return;
        }

        // login successful - create session
        HttpSession session = request.getSession();
        session.setAttribute("student", student);
        session.setAttribute("studentId", student.getId());
        session.setAttribute("studentName", student.getName());

        System.out.println("Login successful: " + student.getEmail());

        // redirect to dashboard
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
