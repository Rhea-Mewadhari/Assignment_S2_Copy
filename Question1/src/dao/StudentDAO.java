package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Course;
import model.Student;
import util.DbConnection;
import util.PasswordUtils;

public class StudentDAO {

    // insert student
    public boolean insertStudent(Student student) throws SQLException {
        String sql = "INSERT INTO Students (FirstName, LastName, Email, Password) VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, student.getFirstName());
            stmt.setString(2, student.getLastName());
            stmt.setString(3, student.getEmail());

            // encrypt
            String hashedPassword = PasswordUtils.hashPassword(student.getPassword());
            stmt.setString(4, hashedPassword);

            return stmt.executeUpdate() > 0;
        }
    }

    // fetch all students
    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Students";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Student s = new Student();
                s.setStudentId(rs.getInt("StudentId"));
                s.setFirstName(rs.getString("FirstName"));
                s.setLastName(rs.getString("LastName"));
                s.setEmail(rs.getString("Email"));
                s.setPassword(rs.getString("Password"));
                list.add(s);
            }
        }

        return list;
    }

    public Student getStudentByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM Students WHERE Email = ?";
        try (Connection conn = DbConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student();
                    s.setStudentId(rs.getInt("StudentId"));
                    s.setFirstName(rs.getString("FirstName"));
                    s.setLastName(rs.getString("LastName"));
                    s.setEmail(rs.getString("Email"));
                    s.setPassword(rs.getString("Password"));
                    return s;
                }
            }
        }
        return null;
    }

    public List<Course> getCoursesForStudent(int studentId) throws SQLException {
        List<Course> courses = new ArrayList<>();

        String sql = 
            "SELECT c.* FROM Courses c "+
            "JOIN StudentCourse sc ON c.CourseId = sc.CourseId "+
            "WHERE sc.StudentId = ?";
        
        try (Connection conn = DbConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Course c = new Course();
                    c.setCourseId(rs.getInt("CourseId"));
                    c.setCourseName(rs.getString("CourseName"));
                    c.setCourseCode(rs.getString("CourseCode"));
                    c.setCourseSchedule(rs.getString("CourseSchedule"));
                    c.setFacultyId(rs.getInt("FacultyId"));
                    courses.add(c);
                }
            }
        }

        return courses;
    }
    
    public boolean updateStudent(Student s) throws SQLException {
        String sql = "UPDATE Students SET FirstName = ?, LastName = ?, Email = ? WHERE StudentId = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, s.getFirstName());
            stmt.setString(2, s.getLastName());
            stmt.setString(3, s.getEmail());
            stmt.setInt(4, s.getStudentId());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM Students WHERE StudentId = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            return stmt.executeUpdate() > 0;
        }
    }

}