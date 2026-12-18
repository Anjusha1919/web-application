package com.alumini.servlet.dao;

import java.sql.*;
import java.util.*;

import com.alumini.servlet.model.User;
import com.alumini.servlet.util.DBUtil;

public class UserDAO {

    public boolean register(User u) {

        String sql = "INSERT INTO alumni_users(username,password,email) VALUES(?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean login(String username, String password) {

        String sql = "SELECT id FROM alumni_users WHERE username=? AND password=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT id,username,email,created_at FROM alumni_users ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setCreatedAt(rs.getString("created_at"));

                users.add(u);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return users;
    }
}