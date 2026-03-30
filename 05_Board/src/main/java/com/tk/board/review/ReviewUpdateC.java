package com.tk.board.review;

import com.tk.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/review-update")
public class ReviewUpdateC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //
        ReviewDAO.RDAO.getReview(request);

        request.setAttribute("content", "jsp/review/review_update.jsp");
        AccountDAO.ADAO.loginCheck(request);
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 수정일
        ReviewDAO.RDAO.updateReview(request);

        response.sendRedirect("review-detail?pk="+request.getParameter("no"));

//        request.setAttribute("content", "jsp/review/review_update.jsp");
//        AccountDAO.ADAO.loginCheck(request);
//        request.getRequestDispatcher("index.jsp").forward(request, response);



    }

    public void destroy() {
    }
}