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
	//1.값받기
	int n = Integer.parseInt(request.getParameter("num"));
	String result = "";
	String color = "";
	
	if (n % 2 == 1) {
		result ="hole";
		color = "purple";
	} else {
		result ="jjack";
		color ="tomato";
	}
	%>

	<h1 style="color: <%=color%>"><%=result %></h1>	
	
</body>
</html>