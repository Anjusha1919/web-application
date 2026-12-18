package com.alumini.servlet.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.alumini.servlet.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.sendRedirect("login.html?error=1");
        }
    }
}