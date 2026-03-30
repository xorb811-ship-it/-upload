package com.tk.board.m1;

import com.tk.board.account.AccountDAO;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/menu1")
public class Menu1C extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        request.setAttribute("content", "jsp/m1/menu1.jsp");
        AccountDAO.ADAO.loginCheck(request);
        request.getRequestDispatcher("index.jsp").forward(request,response);



    }

    public void destroy() {
    }
}