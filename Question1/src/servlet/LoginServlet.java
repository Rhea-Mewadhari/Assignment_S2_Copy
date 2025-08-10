package servlet;

import dao.FacultyDAO;
import dao.StudentDAO;
import model.Faculty;
import model.Student;
import util.PasswordUtils;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String roleOption = request.getParameter("role");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        System.out.println("Login attempt: role=" + roleOption + ", email=" + email);

        if (email == null || password == null) {
            if ("1".equals(roleOption)) {
                request.getRequestDispatcher("/FacultyLogin.jsp").forward(request, response);
            } else if ("2".equals(roleOption)) {
                request.getRequestDispatcher("/StudentLogin.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Please select a valid role.");
                request.getRequestDispatcher("/main.jsp").forward(request, response);
            }
            return;
        }

        String hashedPassword = PasswordUtils.hashPassword(password);

        try {
            if ("1".equals(roleOption)) {                
                FacultyDAO facultyDAO = new FacultyDAO();
                Faculty faculty = facultyDAO.getFacultyByEmail(email);

                if (faculty == null) {
                    System.out.println("Faculty not found for email: " + email);
                    request.setAttribute("error", "Faculty email not found.");
                    request.getRequestDispatcher("/FacultyLogin.jsp").forward(request, response);
                    return;
                }

                if (!faculty.getPassword().equals(hashedPassword)) {
                    System.out.println("Incorrect password for faculty ID: " + faculty.getFacultyId());
                    request.setAttribute("error", "Incorrect password.");
                    request.getRequestDispatcher("/FacultyLogin.jsp").forward(request, response);
                    return;
                }

                System.out.println("Faculty login successful. ID: " + faculty.getFacultyId());

                HttpSession session = request.getSession();
                session.setAttribute("faculty", faculty);
                
                if (faculty.getRoleId() == 2) {
                    response.sendRedirect("admin/courses"); 
                } else {
                    response.sendRedirect("faculty/courses"); 
                }

            } else if ("2".equals(roleOption)) {                
                StudentDAO studentDAO = new StudentDAO();
                Student student = studentDAO.getStudentByEmail(email);

                if (student == null) {
                    System.out.println("Student not found for email: " + email);
                    request.setAttribute("error", "Student email not found.");
                    request.getRequestDispatcher("/StudentLogin.jsp").forward(request, response);
                    return;
                }

                if (!student.getPassword().equals(hashedPassword)) {
                    System.out.println("Incorrect password for student ID: " + student.getStudentId());
                    request.setAttribute("error", "Incorrect password.");
                    request.getRequestDispatcher("/StudentLogin.jsp").forward(request, response);
                    return;
                }

                System.out.println("Student login successful. ID: " + student.getStudentId());

                HttpSession session = request.getSession();
                session.setAttribute("student", student);

                response.sendRedirect("student/courses");

            } else {
                System.out.println("Invalid role selection: " + roleOption);
                request.setAttribute("error", "Invalid role selection.");
                request.getRequestDispatcher("/main.jsp").forward(request, response);
            }

        } catch (SQLException e) {
            System.out.println("SQLException during login: " + e.getMessage());
            throw new ServletException("Login error", e);
        }
    }
}