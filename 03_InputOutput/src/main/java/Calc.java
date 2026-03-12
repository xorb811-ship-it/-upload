
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Calc")
public class Calc extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
//		String xx = request.getParameter("x");
//		String yy = request.getParameter("y");
//		System.out.println(xx);
//		System.out.println(yy);

		int xxx = Integer.parseInt(request.getParameter("x"));
		int yyy = Integer.parseInt(request.getParameter("y"));

		// 브라우저에 무언가를 쓰고 싶음! html

		response.setCharacterEncoding("utf-8");
		PrintWriter out = response.getWriter();
		out.print("<html>");

		out.print("<head>");
		out.print("<meta charset=\"UTF-8\">");

		out.print("</head>");

		out.print("<body>");

		out.print("<div  style=\"width: 500px; height: 500px; background-color: ivory; border: 2px solid \">");

		out.printf("<div> %d + %d = %d</div>", xxx, yyy, xxx + yyy);
		out.printf("<div> %d - %d = %d</div>", xxx, yyy, xxx - yyy);
		out.printf("<div> %d * %d = %d</div>", xxx, yyy, xxx * yyy);
		out.printf("<div> %d / %d = %d</div>", xxx, yyy, xxx / yyy);

		out.print("</div>");

		out.print("</body>");

		out.print("</html>");

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
	}

}
