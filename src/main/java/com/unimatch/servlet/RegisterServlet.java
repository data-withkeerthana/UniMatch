package com.unimatch.servlet;

import com.unimatch.dao.StudentDAO;
import com.unimatch.model.Student;
import com.unimatch.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        // validate inputs
        if (name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {

            request.setAttribute("error", "All fields are required!");
            request.getRequestDispatcher("/jsp/register.jsp").forward(request, response);
            return;
        }

        // check if passwords match
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match!");
            request.getRequestDispatcher("/jsp/register.jsp").forward(request, response);
            return;
        }

        // check password length
        if (password.length() < 6) {
            request.setAttribute("error", "Password must be at least 6 characters!");
            request.getRequestDispatcher("/jsp/register.jsp").forward(request, response);
            return;
        }

        // check if email already exists
        if (studentDAO.emailExists(email.trim())) {
            request.setAttribute("error", "Email already registered! Please login.");
            request.getRequestDispatcher("/jsp/register.jsp").forward(request, response);
            return;
        }

        // hash password and register
        String hashedPassword = PasswordUtil.hashPassword(password);
        Student student = new Student(name.trim(), email.trim(), hashedPassword);

        boolean success = studentDAO.registerStudent(student);

        if (success) {
            System.out.println("Registration successful for: " + email);
            request.setAttribute("success", "Registration successful! Please login.");
            request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Registration failed. Please try again.");
            request.getRequestDispatcher("/jsp/register.jsp").forward(request, response);
        }
    }
}
