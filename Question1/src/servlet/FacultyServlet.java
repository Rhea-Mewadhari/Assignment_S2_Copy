package servlet;

import dao.CourseDAO;
import dao.StudentCourseDAO;
import model.Course;
import model.Faculty;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class FacultyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Faculty faculty = (session != null) ? (Faculty) session.getAttribute("faculty") : null;

        if (faculty == null) {
            response.sendRedirect("FacultyLogin.jsp");
            return;
        }

        CourseDAO dao = new CourseDAO();
        try {
            List<Course> courses = dao.getCoursesByFacultyId(faculty.getFacultyId());
            request.setAttribute("facultyCourses", courses);
            request.getRequestDispatcher("/facultyCourses.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Error retrieving faculty courses", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Faculty faculty = (session != null) ? (Faculty) session.getAttribute("faculty") : null;

        if (faculty == null) {
            response.sendRedirect("FacultyLogin.jsp");
            return;
        }

        String action = request.getParameter("action");  
        String role = faculty.getRoleId() == 2 ? "Admin" : "Faculty";

        try {
            if ("enroll".equalsIgnoreCase(action)) {
                int studentId = Integer.parseInt(request.getParameter("studentId"));
                int courseId = Integer.parseInt(request.getParameter("courseId"));

                StudentCourseDAO scDAO = new StudentCourseDAO();
                boolean success = scDAO.enrollStudent(studentId, courseId, role);

                if (success) {
                    request.setAttribute("success", "Student enrolled successfully.");
                } else {
                    request.setAttribute("error", "Failed to enroll student.");
                }

            } else if ("unenroll".equalsIgnoreCase(action)) {
                int studentId = Integer.parseInt(request.getParameter("studentId"));
                int courseId = Integer.parseInt(request.getParameter("courseId"));

                StudentCourseDAO scDAO = new StudentCourseDAO();
                boolean success = scDAO.unenrollStudent(studentId, courseId, role);

                if (success) {
                    request.setAttribute("success", "Student unenrolled successfully.");
                } else {
                    request.setAttribute("error", "Failed to unenroll student.");
                }

            } else {
                // course update
                String courseIdStr = request.getParameter("courseId");
                String schedule = request.getParameter("courseSchedule");
                String newFacultyIdStr = request.getParameter("newFacultyId");

                if (courseIdStr == null || schedule == null || courseIdStr.trim().isEmpty() || schedule.trim().isEmpty()) {
                    request.setAttribute("error", "Course ID and schedule are required.");
                    request.getRequestDispatcher("/facultyCourses.jsp").forward(request, response);
                    return;
                }

                int courseId = Integer.parseInt(courseIdStr);
                Integer newFacultyId = null;
                if (newFacultyIdStr != null && !newFacultyIdStr.trim().isEmpty()) {
                    newFacultyId = Integer.parseInt(newFacultyIdStr);
                }

                CourseDAO dao = new CourseDAO();
                boolean updated = dao.updateCourseDetails(courseId, schedule, newFacultyId);

                if (updated) {
                    request.setAttribute("success", "Course updated successfully.");
                } else {
                    request.setAttribute("error", "Course update failed.");
                }
            }

            doGet(request, response); 

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid input.");
            doGet(request, response);
        } catch (SQLException e) {
            throw new ServletException("Database error during faculty action", e);
        }
    }
}