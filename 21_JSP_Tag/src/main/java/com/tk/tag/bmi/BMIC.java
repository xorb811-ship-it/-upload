package com.tk.tag.bmi;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name="bmic" , value= "/bmi")
public class BMIC extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("contentPage" , "bmi/bmi_input.jsp");
		request.getRequestDispatcher("main.jsp").forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Model.calBmi(request);
		request.setAttribute("contentPage" , "bmi/bmi_output.jsp");
		request.getRequestDispatcher("main.jsp").forward(request, response);

	}

}
