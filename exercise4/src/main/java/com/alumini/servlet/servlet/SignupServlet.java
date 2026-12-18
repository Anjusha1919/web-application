package com.alumini.servlet.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.alumini.servlet.dao.UserDAO;
import com.alumini.servlet.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User u = new User(username, password, email);

        UserDAO dao = new UserDAO();

        PrintWriter out = response.getWriter();

        if (dao.register(u)) {

            out.println("<h2>Sign-up successful!</h2>");
            out.println("<a href='login.html'>Login Now</a>");

        } else {

            out.println("<h3 style='color:red'>Username already exists or registration failed.</h3>");
            out.println("<a href='signup.html'>Try Again</a>");
        }
    }
}