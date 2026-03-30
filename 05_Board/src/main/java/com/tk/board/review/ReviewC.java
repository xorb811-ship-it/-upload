package com.tk.board.review;

import com.tk.board.account.AccountDAO;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/review")
public class ReviewC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 젅체조회하는일
        String page = request.getParameter("p");
        int p = 1;
        if(page != null) {
            p = Integer.parseInt(page);
        }
        ReviewDAO.RDAO.paging(p, request);

        request.setAttribute("content", "jsp/review/review.jsp");
        AccountDAO.ADAO.loginCheck(request);
        request.getRequestDispatcher("index.jsp").forward(request, response);


    }

    public void destroy() {
    }
}