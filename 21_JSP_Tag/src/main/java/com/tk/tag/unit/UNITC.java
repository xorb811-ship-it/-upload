package com.tk.tag.unit;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "unitc", value = "/unit")
public class UNITC extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    //일해야지~
        request.setAttribute("contentPage" , "unit/unit_input.jsp");
        request.getRequestDispatcher("main.jsp").forward(request,response);

    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //일해야지~
        UnitModel.calc(request);
        request.setAttribute("contentPage" , "unit/unit_output.jsp");
        request.getRequestDispatcher("main.jsp").forward(request,response);

    }

    public void destroy() {
    }
}