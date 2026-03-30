package com.tk.board.review;

import com.tk.board.account.AccountDAO;
import com.tk.board.movie.MovieDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/review-add")
public class ReviewAddC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        AccountDAO.ADAO.loginCheck(request);
        request.setAttribute("content", "jsp/review/review_add.jsp");
        request.getRequestDispatcher("index.jsp").forward(request, response);


    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //등록하는일
        ReviewDAO.RDAO.addReview(request);

//        ReviewDAO.RDAO.showAllReview(request);
//        AccountDAO.ADAO.loginCheck(request);
//        request.setAttribute("content", "jsp/review/review.jsp");
//        request.getRequestDispatcher("index.jsp").forward(request, response);
         response.sendRedirect("review");

    }

    public void destroy() {
    }
}