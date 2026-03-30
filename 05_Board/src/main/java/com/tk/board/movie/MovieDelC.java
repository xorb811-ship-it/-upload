package com.tk.board.movie;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/delC")
public class MovieDelC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MovieDAO.MDAO.delMovie(request);
        response.sendRedirect("movie");

    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MovieDAO.MDAO.addMovie(request);
        response.sendRedirect("/movie");
    }

    public void destroy() {
    }
}