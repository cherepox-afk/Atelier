/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.atelier.dao;

import org.example.atelier.controller.ConnectionDB;
import org.example.atelier.model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public User findByLogin(String login) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM \"user\" WHERE login = ?";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, login);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapUser(rs);
                }
            }
        }
        return null;
    }

    public void changePassword(String login, String newPassword) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE \"user\" SET password = ? WHERE login = ?";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, newPassword);
                ps.setString(2, login);
                ps.executeUpdate();
        }
    }
    
    public void clearMustChangePassword(String login) 
        throws SQLException, ClassNotFoundException {
            String sql = "UPDATE \"user\" SET must_change_password = false WHERE login = ?";
            try (Connection conn = ConnectionDB.connectDB();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, login);
                    ps.executeUpdate();
        }
    }

    public void updateLastActiveDate(String login) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE \"user\" SET last_active_date = ? WHERE login = ?";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
                ps.setString(2, login);
                ps.executeUpdate();
        }
    }

    public void updateLastActiveDateById(int id) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE \"user\" SET last_active_date = ? WHERE id_user = ?";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
                ps.setInt(2, id);
                ps.executeUpdate();
        }
    }

    public void resetFailedAttempts(String login) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE \"user\" SET failed_attempts = 0 WHERE login = ?";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, login);
                ps.executeUpdate();
        }
    }

    public void blockUser(String login) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE \"user\" SET is_blocked = true WHERE login = ?";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, login);
                ps.executeUpdate();
        }
    }

    public void unblockUserById(int id) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE \"user\" SET is_blocked = false, failed_attempts = 0, last_active_date = ? WHERE id_user = ?";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
                ps.setInt(2, id);
                ps.executeUpdate();
        }
    }

        public List<User> getAllUsers() throws SQLException, ClassNotFoundException {
            List<User> list = new ArrayList<>();
            String sql = "SELECT * FROM \"user\" ORDER BY id_user";
            try (Connection conn = ConnectionDB.connectDB();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    list.add(mapUser(rs));
                }
            }
            return list;
        }

    public void addUser(User user) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO \"user\" (login, password, role, last_name, first_name, " +
                     "middle_name, must_change_password, last_active_date) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, now())";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, user.getLogin());
                ps.setString(2, user.getPassword());
                ps.setString(3, user.getRole());
                ps.setString(4, user.getLastName());
                ps.setString(5, user.getFirstName());
                ps.setString(6, user.getMiddleName());
                ps.setBoolean(7, user.isMustChangePassword());
                ps.executeUpdate();
        }
    }

    public void updateUser(User user) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE \"user\" SET role = ?, last_name = ?, first_name = ?, " +
                     "middle_name = ?, is_blocked = ?, must_change_password = ?, " +
                     "failed_attempts = ?, last_active_date = ? WHERE id_user = ?";
        try (Connection conn = ConnectionDB.connectDB();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, user.getRole());
                ps.setString(2, user.getLastName());
                ps.setString(3, user.getFirstName());
                if (user.getMiddleName() == null || user.getMiddleName().isEmpty())
                    ps.setNull(4, Types.VARCHAR);
                else
                    ps.setString(4, user.getMiddleName());
                ps.setBoolean(5, user.isBlocked());
                ps.setBoolean(6, user.isMustChangePassword());
                ps.setInt(7, user.getFailedAttempts());
                ps.setTimestamp(8, user.getLastActiveDate());
                ps.setInt(9, user.getId());
                ps.executeUpdate();
        }
    }

    public boolean loginExists(String login) throws SQLException, ClassNotFoundException {
        String sql = "SELECT COUNT(*) FROM \"user\" WHERE login = ?";
        try (Connection conn = ConnectionDB.connectDB();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    private User mapUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id_user"));
        u.setLogin(rs.getString("login"));
        u.setPassword(rs.getString("password"));
        u.setRole(rs.getString("role"));
        u.setLastName(rs.getString("last_name"));
        u.setFirstName(rs.getString("first_name"));
        u.setMiddleName(rs.getString("middle_name"));
        u.setBlocked(rs.getBoolean("is_blocked"));
        u.setMustChangePassword(rs.getBoolean("must_change_password"));
        u.setLastActiveDate(rs.getTimestamp("last_active_date"));
        u.setFailedAttempts(rs.getInt("failed_attempts"));
        return u;
    }
    
    public void setFailedAttempts(String login, int attempts) throws SQLException, ClassNotFoundException {
    String sql = "UPDATE \"user\" SET failed_attempts = ? WHERE login = ?";
    try (Connection conn = ConnectionDB.connectDB();
        PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, attempts);
            ps.setString(2, login);
            ps.executeUpdate();
        }
    }
}
