package com.tk.el.pay;

import javax.servlet.http.HttpServletRequest;

public class Model {

	public static void clac(HttpServletRequest request) {

		int earn = Integer.parseInt(request.getParameter("earn"));
		int spend = Integer.parseInt(request.getParameter("spend"));

		System.out.println(earn);
		System.out.println(spend);

		int remain = earn - spend;

		// 결과에서 뭐 슬지
		// 번돈, 쓴돈, 남은돈

		// 뭉쳐서 보내장~ (객체)

		Result r = new Result(earn, spend, remain);
		request.setAttribute("rr", r);

	}

    public static void calAge(HttpServletRequest request) {

    }
}
