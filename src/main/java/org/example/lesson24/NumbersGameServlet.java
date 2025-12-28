package org.example.lesson24;

import java.io.*;
import java.util.Random;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/game")
public class NumbersGameServlet extends HttpServlet {
    public void init() {}

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String num = request.getParameter("number");
        if(num == null || num.trim().isEmpty()){
            num = "1";
            response.getWriter().println("Invalid entry format. Your number will be 1");
        }

        int numberUser;
        try {
            numberUser = Integer.parseInt(num);
        } catch(NumberFormatException e){
            numberUser = 1;
            response.getWriter().println("Invalid entry format. Your number will be 1");
        }

        if(numberUser < 0 || numberUser > 10){
            numberUser = 1;
            response.getWriter().println("Invalid entry format. Your number will be 1");
        }

        Random random = new Random();
        int number = random.nextInt(11);

        if(numberUser > number){
            response.getWriter().println("You won. My number - " + number);
        } else if(numberUser < number){
            response.getWriter().println("You lost. My number - " + number);
        } else {
            response.getWriter().println("Draw. My number - " + number);
        }
    }

    public void destroy() {}
}