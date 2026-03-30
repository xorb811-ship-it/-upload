package com.tk.web;

import java.io.*;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/all")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //전체 조회하는 일
        request.setAttribute("members", MemberDAO.getAllMember());
        //어디로 ...?
        request.getRequestDispatcher("member_list.jsp").forward(request,response);


    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MemberDAO.addMember(M.getMember(request));
        response.sendRedirect("all");

    }

    public void destroy() {
    }
}