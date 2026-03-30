package com.tk.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/up") // 앞에 name value 안써도 되용~
public class ResUpC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //업데이트하는 일
        ResM.upResName(request);
        //어디로?????
        response.sendRedirect("show");

    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    //등록하는일

    }

    public void destroy() {
    }
}