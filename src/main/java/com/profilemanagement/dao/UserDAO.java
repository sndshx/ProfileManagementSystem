package com.profilemanagement.dao;

import com.profilemanagement.model.User;
import com.profilemanagement.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public boolean insertUser(User user) {
        String sql = "INSERT INTO profile(name, email, password) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.out.println("Connection is null.");
                return false;
            }

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, user.getName());
            pst.setString(2, user.getEmail());
            pst.setString(3, user.getPassword());

            int rows = pst.executeUpdate();
            pst.close();

            return rows > 0;
        } catch (Exception e) {
            System.out.println("Insert error: " + e.getMessage());
            return false;
        }
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM profile";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.out.println("Connection is null.");
                return users;
            }

            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                User user = new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                );
                users.add(user);
            }

            rs.close();
            pst.close();
        } catch (Exception e) {
            System.out.println("Fetch all error: " + e.getMessage());
        }

        return users;
    }

    public User getUserById(int id) {
        String sql = "SELECT * FROM profile WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.out.println("Connection is null.");
                return null;
            }

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                User user = new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                );
                rs.close();
                pst.close();
                return user;
            }

            rs.close();
            pst.close();
        } catch (Exception e) {
            System.out.println("Fetch by ID error: " + e.getMessage());
        }

        return null;
    }
}