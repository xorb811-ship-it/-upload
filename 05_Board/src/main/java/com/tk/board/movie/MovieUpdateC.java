package com.tk.board.movie;

import com.tk.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/edit")
public class MovieUpdateC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //그 영화 하나 정보를 가져오기
        MovieDAO.MDAO.getMovie(request);
        // 어디로??
        request.setAttribute("content", "jsp/movie/movie_edit.jsp");
        AccountDAO.ADAO.loginCheck(request);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        //수정하는 일
        MovieDAO.MDAO.updateMovie2(request);
        // 어디로??
//        MovieDAO.getMovie(request);
//        request.setAttribute("content", "movie_detail.jsp");
//        request.getRequestDispatcher("index.jsp").forward(request, response);
        AccountDAO.ADAO.loginCheck(request);
        response.sendRedirect("detail-movie?no=" + request.getAttribute("noo"));
    }

    public void destroy() {
    }
}