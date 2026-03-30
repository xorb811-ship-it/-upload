package com.tk.board.account;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AccountDelC", value = "/user-delete")
public class AccountDelC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        AccountDAO.ADAO.delUser(request);

        response.sendRedirect("hello-servlet");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        if (AccountDAO.ADAO.delUser(request)) {
            //삭제가 성공했을때
            response.sendRedirect("hello-servlet");
        } else {
            //삭제가 실패했을때
            response.sendRedirect("user-info");
        }


    }

    public void destroy() {
    }
}