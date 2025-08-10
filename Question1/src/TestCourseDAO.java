import dao.CourseDAO;
import java.sql.SQLException;
import java.util.List;
import model.Course;

public class TestCourseDAO {
    public static void main(String[] args) {
        CourseDAO dao = new CourseDAO();

        try {
            // Insert 3 sample courses
            Course c1 = new Course();
            c1.setCourseName("Introduction to Java");
            c1.setCourseCode("PRO734");
            c1.setCourseSchedule("Mon 9AM-11AM");
            c1.setFacultyId(1);

            Course c2 = new Course();
            c2.setCourseName("Database Systems");
            c2.setCourseCode("CS202");
            c2.setCourseSchedule("Tue 2PM-4PM");
            c2.setFacultyId(2);

            Course c3 = new Course();
            c3.setCourseName("Web Development");
            c3.setCourseCode("CS303");
            c3.setCourseSchedule("Wed 10AM-12PM");
            c3.setFacultyId(1);

            dao.insertCourse(c1);
            dao.insertCourse(c2);
            dao.insertCourse(c3);

            System.out.println("Inserted 3 courses.\n");

            // Display all courses
            List<Course> list = dao.getAllCourses();
            System.out.println("All Courses:");
            for (Course c : list) {
                System.out.println(c.getCourseId() + ": " + c.getCourseCode() + " - " + c.getCourseName() +
                        " (" + c.getCourseSchedule() + ", Faculty ID: " + c.getFacultyId() + ")");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}