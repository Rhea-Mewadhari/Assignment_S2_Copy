package dao;

import util.DbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoleDAO {

    // fetch all roles
    public List<String> getAllRoles() throws SQLException {
        List<String> roles = new ArrayList<>();
        String sql = "SELECT RoleName FROM Role";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                roles.add(rs.getString("RoleName"));
            }
        }

        return roles;
    }

    // fetch role by id
    public String getRoleById(int roleId) throws SQLException {
        String sql = "SELECT RoleName FROM Role WHERE RoleId = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, roleId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("RoleName");
                }
            }
        }

        return null;
    }

    // insert new role
    public boolean insertRole(String roleName) throws SQLException {
        String sql = "INSERT INTO Role (RoleName) VALUES (?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, roleName);
            return stmt.executeUpdate() > 0;
        }
    }

    // delete role by id
    public boolean deleteRole(int roleId) throws SQLException {
        String sql = "DELETE FROM Role WHERE RoleId = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, roleId);
            return stmt.executeUpdate() > 0;
        }
    }
}