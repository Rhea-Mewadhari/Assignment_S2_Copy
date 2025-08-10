package servlet;

import dao.FacultyDAO;
import model.Faculty;
import util.PasswordUtils;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class AdminFacultyServlet extends HttpServlet {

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
	        List<Faculty> allFaculty = new FacultyDAO().getAllFaculty();
	        request.setAttribute("activeTab", "faculty");
	        request.setAttribute("allFaculty", allFaculty);
	        request.getRequestDispatcher("/adminDashboard.jsp").forward(request, response);
	    } catch (SQLException e) {
	        throw new ServletException("Failed to load faculty list", e);
	    }
	}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        FacultyDAO dao = new FacultyDAO();

        try {
            if ("add".equalsIgnoreCase(action)) {
                Faculty newFaculty = new Faculty();
                newFaculty.setFirstName(request.getParameter("firstName"));
                newFaculty.setLastName(request.getParameter("lastName"));
                newFaculty.setEmail(request.getParameter("email"));
                newFaculty.setRoleId(Integer.parseInt(request.getParameter("roleId")));
                newFaculty.setPassword(PasswordUtils.hashPassword(request.getParameter("password")));

                dao.insertFaculty(newFaculty);

            } else if ("delete".equalsIgnoreCase(action)) {
                int id = Integer.parseInt(request.getParameter("facultyId"));
                dao.deleteFaculty(id);

            } else if ("update".equalsIgnoreCase(action)) {
                Faculty updated = new Faculty();
                updated.setFacultyId(Integer.parseInt(request.getParameter("facultyId")));
                updated.setFirstName(request.getParameter("firstName"));
                updated.setLastName(request.getParameter("lastName"));
                updated.setEmail(request.getParameter("email"));
                updated.setRoleId(Integer.parseInt(request.getParameter("roleId")));
                
                dao.updateFaculty(updated);
            }
            
            doGet(request, response);

        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("Failed to perform faculty action", e);
        }
    }
}