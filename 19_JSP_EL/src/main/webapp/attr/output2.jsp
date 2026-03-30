<%@page import="com.tk.attr.Result"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	// 값 받아서 쓰기 ㅅ계산 x

	Result r = (Result) request.getAttribute("rr");
	%>

	<h2>계산결과2222222</h2>
	<div>
		<div>
			상품가격 :
			<%=r.getPrice()%>
		</div>
		<div>
			지불한 돈:
			<%=r.getMoney()%>
			<div>
				잔돈 :
				<%=r.getEx()%>
				<div>
					멘트 :
					<%=r.getSay()%>

				</div>
				<hr>
				<%=request.getParameter("p")%>
				<br>
				<%=request.getParameter("m")%>

				<!-- 1. 돈이모자를때만 버튼이 나오게 [얼마모자란데요?] 버튼을 누르면 output3.jsp에서 모자른 금액안내
	상품이 10000원, 나 5000원, 5000원이 모자라요~
 -->
				<%
				//if(r.getEx < 0)
				if (r.getMoney() < r.getPrice()) {
					int howmuch = r.getPrice() - r.getMoney();
				%>

				<a href="output3.jsp?howmuch=<%=howmuch%>">
					<button>얼마나 모자른데요?</button>
				</a> <a href="output3.jsp?howmuch=<%=r.getEx() * -1%>">
					<button>얼마나 모자른데요?</button>
				</a> <a href="output3.jsp?howmuch=<%=r.getPrice() - r.getMoney()%>">
					<button>얼마나 모자른데요?</button>
				</a>

				<button onclick="location.href=output3.jsp?howmuch=<%=howmuch%>">
					얼마모자른데요?</button>

				<form action="output3.jsp"></form>

				<%
				}
				%>

				<hr>
				<hr>

				<form action="ExController">
					<input name="howmuch" hidden value="<%=r.getEx() * -1%>">
					<button>do</button>


				</form>
				<br>

				<form action="ExController" method="post">
					<input name="asd" value="<%=r.getEx() * -1%>">
					<button>얼마요? 데이터 이미 완성</button>


				</form>
				<br>
				
				<form action="ExController" method="post">
					<input name="asd" value="<%=r.getEx() %>">
					<button>얼마요? 데이터 미완성</button>


				</form>
</body>
</html>