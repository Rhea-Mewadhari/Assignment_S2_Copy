package servlet;

import dao.StudentDAO;
import model.Course;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class StudentCourseViewServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String studentIdStr = request.getParameter("studentId");

        if (studentIdStr == null || studentIdStr.trim().isEmpty()) {
            request.setAttribute("error", "Student ID is required.");
            request.getRequestDispatcher("/studentHome.jsp").forward(request, response);
            return;
        }

        int studentId;
        try {
            studentId = Integer.parseInt(studentIdStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid Student ID.");
            request.getRequestDispatcher("/studentHome.jsp").forward(request, response);
            return;
        }

        StudentDAO studentDAO = new StudentDAO();

        try {
            List<Course> courses = studentDAO.getCoursesForStudent(studentId);

            request.setAttribute("studentId", studentId);
            request.setAttribute("studentCourses", courses);

            request.getRequestDispatcher("/studentHome.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Failed to retrieve student schedule", e);
        }
    }
}