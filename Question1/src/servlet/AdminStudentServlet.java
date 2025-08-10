package servlet;

import dao.StudentDAO;
import dao.StudentCourseDAO;
import dao.CourseDAO;
import model.Course;
import model.Faculty;
import model.Student;
import util.PasswordUtils;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminStudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Faculty admin = (session != null) ? (Faculty) session.getAttribute("faculty") : null;

        if (admin == null || admin.getRoleId() != 2) {
            response.sendRedirect(request.getContextPath() + "/FacultyLogin.jsp");
            return;
        }

        try {
            StudentDAO studentDAO = new StudentDAO();
            StudentCourseDAO scDAO = new StudentCourseDAO();

            List<Student> allStudents = studentDAO.getAllStudents();

            Map<Integer, List<Course>> enrollmentMap = new HashMap<>();
            for (Student s : allStudents) {
                List<Course> enrolled = scDAO.getCoursesByStudentId(s.getStudentId());
                enrollmentMap.put(s.getStudentId(), enrolled);
            }

            request.setAttribute("activeTab", "students");
            request.setAttribute("allStudents", allStudents);
            request.setAttribute("studentEnrollments", enrollmentMap);
            request.getRequestDispatcher("/adminDashboard.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Failed to load student data", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        StudentDAO studentDAO = new StudentDAO();
        StudentCourseDAO scDAO = new StudentCourseDAO();

        try {
            if ("add".equalsIgnoreCase(action)) {
                Student s = new Student();
                s.setFirstName(request.getParameter("firstName"));
                s.setLastName(request.getParameter("lastName"));
                s.setEmail(request.getParameter("email"));
                s.setPassword(PasswordUtils.hashPassword(request.getParameter("password")));
                studentDAO.insertStudent(s);

            } else if ("update".equalsIgnoreCase(action)) {
                Student s = new Student();
                s.setStudentId(Integer.parseInt(request.getParameter("studentId")));
                s.setFirstName(request.getParameter("firstName"));
                s.setLastName(request.getParameter("lastName"));
                s.setEmail(request.getParameter("email"));

                studentDAO.updateStudent(s);

            } else if ("delete".equalsIgnoreCase(action)) {
                int studentId = Integer.parseInt(request.getParameter("studentId"));
                studentDAO.deleteStudent(studentId);

            } else if ("enroll".equalsIgnoreCase(action)) {
                int studentId = Integer.parseInt(request.getParameter("studentId"));
                int courseId = Integer.parseInt(request.getParameter("courseId"));
                scDAO.enrollStudent(studentId, courseId, "Admin");

            } else if ("unenroll".equalsIgnoreCase(action)) {
                int studentId = Integer.parseInt(request.getParameter("studentId"));
                int courseId = Integer.parseInt(request.getParameter("courseId"));
                scDAO.unenrollStudent(studentId, courseId, "Admin");
            }

            response.sendRedirect(request.getContextPath() + "/admin/students");

        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("Admin student action failed", e);
        }
    }
}