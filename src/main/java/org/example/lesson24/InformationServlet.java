package org.example.lesson24;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/information")
public class InformationServlet extends HttpServlet{
    int counter = 0;

    public void init() {}

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        LocalDateTime localDateTime = LocalDateTime.now();
        response.getWriter().println("You have entered - " + localDateTime);

        counter++;
        response.getWriter().println("Number of visits - " + counter);
    }

    public void destroy() {}
}