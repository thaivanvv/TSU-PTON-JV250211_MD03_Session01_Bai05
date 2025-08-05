package com.example.bai05;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/login-page")
public class HelloServlet extends HttpServlet {
    private final String userName = "NguyenVanA";
    private final String password = "matkhauco8kytu";
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        String userNameIn = request.getParameter("userName");
        String passwordIn = request.getParameter("password");

        if(userNameIn.equals(userName) && passwordIn.equals(password)){
            response.setContentType("text/html,charset=utf-8");
            PrintWriter out = response.getWriter();
            out.println("<h1>Welcome To My World<h1>");
        } else {
            String announce = "Invalid username or password";
            request.setAttribute("message", announce);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        doPost(request, response);
    }

    public void destroy() {
    }
}