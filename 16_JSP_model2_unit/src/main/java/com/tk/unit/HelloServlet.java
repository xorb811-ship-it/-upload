package com.tk.unit;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    //일해야지~
        UnitModel.calc(request);
        request.getRequestDispatcher("outputSensei.jsp").forward(request,response);

        // 어디로 보낼지


    }

    public void destroy() {
    }
}