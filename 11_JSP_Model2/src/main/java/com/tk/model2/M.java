package com.tk.model2;

import javax.servlet.http.HttpServletRequest;

// M (model) 여기는 비지니스 로직을 정리하는곳!
//계산, 일, db접속 등
public class M {

	public static void calc(HttpServletRequest request) {
		// 값 받기
		int a = Integer.parseInt(request.getParameter("a"));
		int b = Integer.parseInt(request.getParameter("b"));

		int c = a + b;
		request.setAttribute("ccc", c);

	}

}
