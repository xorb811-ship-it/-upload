package com.tk.board.movie;

import com.tk.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/update")
public class MovieUpC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //그 영화 하나 정보를 가져오기
        MovieDAO.MDAO.getMovie(request);
        // 어디로??
        request.setAttribute("content", "jsp/movie/movie_up.jsp");
        AccountDAO.ADAO.loginCheck(request);
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        //수정하는 일
        MovieDAO.MDAO.updateMovie(request);
        // 어디로??
        MovieDAO.MDAO.getMovie(request);
        request.setAttribute("content", "movie_detail.jsp");
        AccountDAO.ADAO.loginCheck(request);
        request.getRequestDispatcher("index.jsp").forward(request, response);
//        response.sendRedirect("detail-movie?no=" + request.getAttribute("noo"));

    }
}