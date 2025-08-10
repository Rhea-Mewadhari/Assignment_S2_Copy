package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Course;
import util.DbConnection;

public class CourseDAO {

    // insert a new course
    public boolean insertCourse(Course course) throws SQLException {
        if (!isFacultyInstructor(course.getFacultyId())) {
            System.out.println("Faculty ID " + course.getFacultyId() + " is not an Instructor.");
            return false;
        }

        String sql = "INSERT INTO Courses (CourseName, CourseCode, CourseSchedule, FacultyId) VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, course.getCourseName());
            stmt.setString(2, course.getCourseCode());
            stmt.setString(3, course.getCourseSchedule());
            stmt.setInt(4, course.getFacultyId());

            return stmt.executeUpdate() > 0;
        }
    }

    // update an existing course
    public boolean updateCourse(Course course) throws SQLException {
        if (!isFacultyInstructor(course.getFacultyId())) {
            System.out.println("Cannot assign faculty ID " + course.getFacultyId() + ": not an Instructor.");
            return false;
        }

        String sql = "UPDATE Courses SET CourseName = ?, CourseCode = ?, CourseSchedule = ?, FacultyId = ? WHERE CourseId = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, course.getCourseName());
            stmt.setString(2, course.getCourseCode());
            stmt.setString(3, course.getCourseSchedule());
            stmt.setInt(4, course.getFacultyId());
            stmt.setInt(5, course.getCourseId());

            return stmt.executeUpdate() > 0;
        }
    }

    // fetch all courses
    public List<Course> getAllCourses() throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM Courses";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Course course = new Course();
                course.setCourseId(rs.getInt("CourseId"));
                course.setCourseName(rs.getString("CourseName"));
                course.setCourseCode(rs.getString("CourseCode"));
                course.setCourseSchedule(rs.getString("CourseSchedule"));
                course.setFacultyId(rs.getInt("FacultyId"));
                courses.add(course);
            }
        }

        return courses;
    }

    // helper checks if faculty is instructor
    private boolean isFacultyInstructor(int facultyId) throws SQLException {
        String sql = 
            "SELECT r.RoleName "+
            "FROM Faculty f "+
            "JOIN Role r ON f.RoleId = r.RoleId "+
            "WHERE f.FacultyId = ?";
        
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, facultyId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return "Instructor".equalsIgnoreCase(rs.getString("RoleName"));
                }
            }
        }

        return false;
    }

    // get courses assigned to specific faculty member
    public List<Course> getCoursesByFacultyId(int facultyId) throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM Courses WHERE FacultyId = ?";

        try (Connection conn = DbConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, facultyId);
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

    // update course details
    public boolean updateCourseDetails(int courseId, String schedule, Integer newFacultyId) throws SQLException {
        String sql;
        boolean updateFaculty = newFacultyId != null;

        if (updateFaculty) {
            sql = "UPDATE Courses SET CourseSchedule = ?, FacultyId = ? WHERE CourseId = ?";
        } else {
            sql = "UPDATE Courses SET CourseSchedule = ? WHERE CourseId = ?";
        }

        try (Connection conn = DbConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, schedule);
            if (updateFaculty) {
                stmt.setInt(2, newFacultyId);
                stmt.setInt(3, courseId);
            } else {
                stmt.setInt(2, courseId);
            }

            return stmt.executeUpdate() > 0;
        }
    }
    
    public boolean deleteCourse(int courseId) throws SQLException {
        String sql = "DELETE FROM Courses WHERE CourseId = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, courseId);
            return stmt.executeUpdate() > 0;
        }
    }

}