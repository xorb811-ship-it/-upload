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
	%>

	<h2>계산결과</h2>
	<div>
		<div>
			상품가격 :
			<%=request.getAttribute("price")%>
		</div>
		<div>
			지불한 돈:
			<%=request.getAttribute("money")%></div>
		<div>
			잔돈 :
			<%=request.getAttribute("ex")%></div>
		<div>
			멘트 :
			<%=request.getAttribute("say")%></div>

	</div>
	<hr>
	<%=request.getParameter("p")%>
	<br>
	<%=request.getParameter("m")%>



</body>
</html>