import dao.FacultyDAO;
import java.sql.SQLException;
import java.util.List;
import model.Faculty;

public class TestFaculty {
    public static void main(String[] args) {
        FacultyDAO dao = new FacultyDAO();

        try {
            // insert faculty
            Faculty f1 = new Faculty();
            f1.setFirstName("Jay1");
            f1.setLastName("Berington");
            f1.setRoleId(1);
            f1.setEmail("j1.ber@gmail.com");
            f1.setPassword("pass123");

            Faculty f2 = new Faculty();
            f2.setFirstName("Admin1");
            f2.setLastName("User");
            f2.setRoleId(2);
            f2.setEmail("admin1@gmail.com");
            f2.setPassword("adminpass");

            dao.insertFaculty(f1);
            dao.insertFaculty(f2);

            System.out.println("Inserted 3 faculty members.\n");

            // Display all faculty
            System.out.println("All Faculty:");
            List<Faculty> list = dao.getAllFaculty();
            for (Faculty f : list) {
                System.out.println(f.getFacultyId() + ": " + f.getFirstName() + " " + f.getLastName() +
                        " (Role ID: " + f.getRoleId() + ", Email: " + f.getEmail() + ")");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}