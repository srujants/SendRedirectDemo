package com.codersarcade;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        if ("admin".equals(user) && "admin123".equals(pass)) {
            // Redirect to welcome page with user as query param
            response.sendRedirect("welcome?user=" + user);
        } else {
            // Redirect to error page
            response.sendRedirect("error.html");
        }
    }
}
