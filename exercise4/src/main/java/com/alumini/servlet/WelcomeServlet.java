package com.alumini.servlet;

import java.io.*;
import java.sql.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.alumini.servlet.dao.UserDAO;
import com.alumini.servlet.model.User;
import com.alumini.servlet.util.DBUtil;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Alumni Welcome</title>");

        out.println("<style>");
        out.println("body{font-family:Arial;background:#edf2f7;}");
        out.println(".box{background:white;width:85%;margin:50px auto;padding:25px;border-radius:10px;box-shadow:0 2px 10px #ccc;}");
        out.println("table{width:100%;border-collapse:collapse;}");
        out.println("th,td{border:1px solid #aaa;padding:8px;text-align:left;}");
        out.println("th{background:#dce7f0;}");
        out.println(".success{color:green;}");
        out.println("</style></head><body>");

        out.println("<div class='box'>");

        out.println("<h2>Welcome, " + escape(username) + "!</h2>");

        out.println("<h3 class='success'>Login successful.</h3>");

        out.println("<h3>Registered Alumni Users</h3>");

        out.println("<table>");
        out.println("<tr><th>ID</th><th>Username</th><th>Email</th><th>Created At</th></tr>");

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT id,username,email,created_at FROM alumni_users ORDER BY id");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                out.println("<tr>");

                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + escape(rs.getString("username")) + "</td>");
                out.println("<td>" + escape(rs.getString("email")) + "</td>");
                out.println("<td>" + rs.getTimestamp("created_at") + "</td>");

                out.println("</tr>");
            }

        } catch (Exception e) {
            out.println("<tr><td colspan='4'>Database error.</td></tr>");
            e.printStackTrace();
        }

        out.println("</table>");

        out.println("<br><a href='LogoutServlet'>Logout</a>");

        out.println("<hr>");

        out.println("<small>Student: 721225ADDA07 | Server time: "
                    + new java.util.Date() + "</small>");

        out.println("</div></body></html>");
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}