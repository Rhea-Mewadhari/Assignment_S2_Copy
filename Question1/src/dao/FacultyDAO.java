package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Faculty;
import util.DbConnection;

public class FacultyDAO {

    // insert new faculty
    public boolean insertFaculty(Faculty faculty) throws SQLException {
        String sql = "INSERT INTO Faculty (FirstName, LastName, RoleId, Email, Password) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, faculty.getFirstName());
            stmt.setString(2, faculty.getLastName());
            stmt.setInt(3, faculty.getRoleId());
            stmt.setString(4, faculty.getEmail());

            String hashedPassword = util.PasswordUtils.hashPassword(faculty.getPassword());
            stmt.setString(5, hashedPassword);

            return stmt.executeUpdate() > 0;
        }
    }

    // get all faculty
    public List<Faculty> getAllFaculty() throws SQLException {
        List<Faculty> list = new ArrayList<>();
        String sql = "SELECT * FROM Faculty";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Faculty f = new Faculty();
                f.setFacultyId(rs.getInt("FacultyId"));
                f.setFirstName(rs.getString("FirstName"));
                f.setLastName(rs.getString("LastName"));
                f.setEmail(rs.getString("Email"));
                f.setRoleId(rs.getInt("RoleId"));
                f.setPassword(rs.getString("Password"));
                list.add(f);
            }
        }

        return list;
    }

    public Faculty getFacultyByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM Faculty WHERE Email = ?";
        try (Connection conn = DbConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Faculty f = new Faculty();
                    f.setFacultyId(rs.getInt("FacultyId"));
                    f.setFirstName(rs.getString("FirstName"));
                    f.setLastName(rs.getString("LastName"));
                    f.setRoleId(rs.getInt("RoleId"));
                    f.setEmail(rs.getString("Email"));
                    f.setPassword(rs.getString("Password"));
                    return f;
                }
            }
        }
        return null;
    }
    
    public boolean deleteFaculty(int id) throws SQLException {
        String sql = "DELETE FROM Faculty WHERE FacultyId = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateFaculty(Faculty f) throws SQLException {
        String sql = "UPDATE Faculty SET FirstName = ?, LastName = ?, Email = ?, RoleId = ? WHERE FacultyId = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, f.getFirstName());
            stmt.setString(2, f.getLastName());
            stmt.setString(3, f.getEmail());
            stmt.setInt(4, f.getRoleId());
            stmt.setInt(5, f.getFacultyId());
            return stmt.executeUpdate() > 0;
        }
    }

}