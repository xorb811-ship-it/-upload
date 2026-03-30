package com.tk.board.review;

import com.tk.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/review-del")
public class ReviewDelC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    // 젅체조회하는일
        ReviewDAO.RDAO.deleteReview(request);
        response.sendRedirect("review");


    }

    public void destroy() {
    }
}