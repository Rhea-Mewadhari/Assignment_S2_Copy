package servlet;

import dao.CourseDAO;
import dao.StudentDAO;
import model.Course;
import model.Student;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class StudentViewServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Student student = (session != null) ? (Student) session.getAttribute("student") : null;

        if (student == null) {
            response.sendRedirect("StudentLogin.jsp");
            return;
        }

        CourseDAO courseDAO = new CourseDAO();
        StudentDAO studentDAO = new StudentDAO();

        try {
            List<Course> allCourses = courseDAO.getAllCourses();
            request.setAttribute("availableCourses", allCourses);

            List<Course> studentCourses = studentDAO.getCoursesForStudent(student.getStudentId());
            request.setAttribute("studentCourses", studentCourses);

            request.getRequestDispatcher("/studentHome.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Error loading student data", e);
        }
    }
}