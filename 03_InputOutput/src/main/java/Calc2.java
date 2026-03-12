
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Calc2")
public class Calc2 extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
//		String xx = request.getParameter("x");
//		String yy = request.getParameter("y");
//		System.out.println(xx);
//		System.out.println(yy);

		int xxx = Integer.parseInt(request.getParameter("x"));
		int yyy = Integer.parseInt(request.getParameter("y"));
		String[] op = request.getParameterValues("oper");
		System.out.println(op);
		System.out.println(xxx);
		System.out.println(yyy);
		// 브라우저에 무언가를 쓰고 싶음! html

		response.setCharacterEncoding("utf-8");
		PrintWriter out = response.getWriter();
		out.print("<html>");

		out.print("<head>");
		out.print("<meta charset=\"UTF-8\">");

		out.print("</head>");

		out.print("<body>");

		out.print("<div  style=\"width: 500px; height: 500px; background-color: ivory; border: 2px solid \">");

		for (String operator : op) {
			// a,b
			if (operator.equals("a")) {
				out.printf("<div s> %d + %d = %d</div>", xxx, yyy, xxx + yyy);

			} else if (operator.equals("b")) {

				out.printf("<div> %d - %d = %d</div>", xxx, yyy, xxx - yyy);

			} else if (operator.equals("c")) {

				out.printf("<div> %d * %d = %d</div>", xxx, yyy, xxx * yyy);
			} else {
				if (yyy == 0) {
					out.print("<div>0으로 나눌 수 없다니까! 수학 안배웠어?,,</div>");
				} else if (yyy != 0) {
					double result = xxx / (double) yyy;
					DecimalFormat df = new DecimalFormat("#.##");
					String ttt = df.format(result);
					out.printf("<div> %d / %d = %s</div>", xxx, yyy, ttt);
				}

			}

		}

		out.print("</div>");

		out.print("<button>다시하기!!<button>");

		out.print("</body>");

		out.print("</html>");

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
	}

}
