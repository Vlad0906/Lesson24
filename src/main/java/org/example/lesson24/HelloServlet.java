package org.example.lesson24;

import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    public void init() {}

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        if(name == null || name.trim().isEmpty()){
            name = "Anonymous user";
        }

        response.getWriter().println("Hi, " + name +  ". This is my first servlet.");
    }

    public void destroy() {}
}