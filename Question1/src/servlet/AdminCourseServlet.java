package servlet;

import dao.CourseDAO;
import model.Course;
import model.Faculty;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class AdminCourseServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false);
	    Faculty faculty = (session != null) ? (Faculty) session.getAttribute("faculty") : null;

	    // Restrict access to Admins only (assuming RoleId = 2 is Admin)
	    if (faculty == null || faculty.getRoleId() != 2) {
	        response.sendRedirect(request.getContextPath() + "/FacultyLogin.jsp");
	        return;
	    }

	    CourseDAO dao = new CourseDAO();
	    try {
	        List<Course> courses = dao.getAllCourses();
	        request.setAttribute("activeTab", "courses"); // ✅ add this line
	        request.setAttribute("allCourses", courses);
	        request.getRequestDispatcher("/adminDashboard.jsp").forward(request, response);

	    } catch (SQLException e) {
	        throw new ServletException("Error loading course data", e);
	    }
	}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Faculty faculty = (session != null) ? (Faculty) session.getAttribute("faculty") : null;

        if (faculty == null || faculty.getRoleId() != 2) {
            response.sendRedirect(request.getContextPath() + "/FacultyLogin.jsp");
            return;
        }

        String action = request.getParameter("action");

        CourseDAO dao = new CourseDAO();

        try {
            if ("add".equalsIgnoreCase(action)) {
                String name = request.getParameter("courseName");
                String code = request.getParameter("courseCode");
                String schedule = request.getParameter("courseSchedule");
                int facultyId = Integer.parseInt(request.getParameter("facultyId"));

                Course course = new Course();
                course.setCourseName(name);
                course.setCourseCode(code);
                course.setCourseSchedule(schedule);
                course.setFacultyId(facultyId);

                boolean success = dao.insertCourse(course);
                if (success) {
                    request.setAttribute("success", "Course added successfully.");
                } else {
                    request.setAttribute("error", "Failed to add course.");
                }

            } else if ("delete".equalsIgnoreCase(action)) {
                int courseId = Integer.parseInt(request.getParameter("courseId"));
                boolean success = dao.deleteCourse(courseId);

                if (success) {
                    request.setAttribute("success", "Course deleted successfully.");
                } else {
                    request.setAttribute("error", "Failed to delete course.");
                }
            }

            // Reload the updated course list
            List<Course> updatedCourses = dao.getAllCourses();
            request.setAttribute("allCourses", updatedCourses);
            request.getRequestDispatcher("/adminDashboard.jsp").forward(request, response);

        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("Admin action failed", e);
        }
    }
}