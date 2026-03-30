package com.tk.board.movie;

import com.tk.board.account.AccountDAO;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/movie")
public class MovieC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String p = request.getParameter("p");
        int page = 1;
        if (p != null) {
            page = Integer.parseInt(p);
        }
        MovieDAO.MDAO.selectAllMovie(request);
        MovieDAO.MDAO.paging(page, request);
        request.setAttribute("content", "jsp/movie/movie.jsp");
        AccountDAO.ADAO.loginCheck(request);
//        request.setAttribute("loginPage", "jsp/account/login.jsp");
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MovieDAO.MDAO.addMovie(request);
        response.sendRedirect("/movie");
    }

    public void destroy() {
    }
}