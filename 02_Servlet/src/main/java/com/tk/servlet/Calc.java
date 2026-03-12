package com.tk.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Calc")
public class Calc extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String x = request.getParameter("x");
		String y = request.getParameter("y");
//		int xi = Integer.parseInt(x);
//		int yi = Integer.parseInt(y);
		System.out.println(x);
		System.out.println(y);

		// 브라우저에 무언가를 쓰고 싶음! html

		response.setCharacterEncoding("utf-8");
		PrintWriter out = response.getWriter();
		out.print("<html>");

		out.print("<head>");
		out.print("<meta charset=\"UTF-8\">");

		out.print("</head>");

		out.print("<body>");

		out.print("</body>");

		out.print("</html>");

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
	}

}
