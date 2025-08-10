package dao;

import model.Course;
import util.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentCourseDAO {

    // get all courses by student id
    public List<Course> getCoursesByStudentId(int studentId) throws SQLException {
        List<Course> courses = new ArrayList<>();

        String sql = 
            "SELECT c.* FROM Courses c "+
            "INNER JOIN StudentCourse sc ON c.CourseId = sc.CourseId "+
            "WHERE sc.StudentId = ?";
        
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Course course = new Course();
                    course.setCourseId(rs.getInt("CourseId"));
                    course.setCourseCode(rs.getString("CourseCode"));
                    course.setCourseName(rs.getString("CourseName"));
                    course.setCourseSchedule(rs.getString("CourseSchedule"));
                    course.setFacultyId(rs.getInt("FacultyId"));
                    courses.add(course);
                }
            }
        }

        return courses;
    }

    // enroll student into course
    public boolean enrollStudent(int studentId, int courseId, String role) throws SQLException {
        if (!"Admin".equalsIgnoreCase(role)) {
            System.out.println("Access denied: Only Admins can enroll students.");
            return false;
        }

        String sql = "INSERT INTO StudentCourse (StudentId, CourseId) VALUES (?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, courseId);

            return stmt.executeUpdate() > 0;
        }
    }

    // unenroll student from course
    public boolean unenrollStudent(int studentId, int courseId, String role) throws SQLException {
        if (!"Admin".equalsIgnoreCase(role)) {
            System.out.println("Access denied: Only Admins can remove enrollments.");
            return false;
        }

        String sql = "DELETE FROM StudentCourse WHERE StudentId = ? AND CourseId = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, courseId);

            return stmt.executeUpdate() > 0;
        }
    }
}