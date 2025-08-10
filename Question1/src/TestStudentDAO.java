import dao.StudentDAO;
import java.sql.SQLException;
import java.util.List;
import model.Student;

public class TestStudentDAO {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        try {
            // insert sample students
            Student s1 = new Student();
            s1.setFirstName("Rhea");
            s1.setLastName("Mewadhari");
            s1.setEmail("rhea@student.com");
            s1.setPassword("pass123");

            Student s2 = new Student();
            s2.setFirstName("Kiara");
            s2.setLastName("Smith");
            s2.setEmail("kiara@student.com");
            s2.setPassword("secure456");

            dao.insertStudent(s1);
            dao.insertStudent(s2);

            System.out.println("Inserted sample students.\n");

            // display all students
            List<Student> list = dao.getAllStudents();
            System.out.println("All Students:");
            for (Student s : list) {
                System.out.println(s.getStudentId() + ": " + s.getFirstName() + " " + s.getLastName()
                        + " (" + s.getEmail() + ")");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}