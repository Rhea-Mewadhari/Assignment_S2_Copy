import dao.RoleDAO;
import java.sql.SQLException;
import java.util.List;

public class TestRole {
    public static void main(String[] args) {
        RoleDAO roleDAO = new RoleDAO();

        try {
            // insert roles
            boolean inserted1 = roleDAO.insertRole("Instructor");
            boolean inserted2 = roleDAO.insertRole("Admin");

            if (inserted1 && inserted2) {
                System.out.println("Roles inserted successfully.\n");
            } else {
                System.out.println("Some roles may not have been inserted.");
            }

            // display all roles
            System.out.println("All Roles:");
            List<String> roles = roleDAO.getAllRoles();
            for (String role : roles) {
                System.out.println("- " + role);
            }

            //get role by id
            int testId = 1;
            String roleName = roleDAO.getRoleById(testId);
            if (roleName != null) {
                System.out.println("\nRole with ID " + testId + ": " + roleName);
            } else {
                System.out.println("\nNo role found with ID " + testId);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}