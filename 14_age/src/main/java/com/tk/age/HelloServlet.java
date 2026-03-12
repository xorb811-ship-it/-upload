package com.tk.age;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

import static javax.enterprise.inject.Model.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        Model.calAge(request);
        request.getRequestDispatcher("output.jsp").forward(request,response);


    }

    public void destroy() {
    }
}