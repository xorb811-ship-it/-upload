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
	request.setCharacterEncoding("utf-8");
	// 값 받기

	String id = request.getParameter("id");
	String pw = request.getParameter("pw");
	String sentence = "";
	if (id.equals("tk")) {
		if (pw.equals("tk1004")) {
			sentence = "login success!";
		} else {
			sentence = "password error!";
		}
	} else {
		sentence = "not exist!";
	}
	%>


	<div>
		<h1>
			ID :
			<%=id%></h1>
	</div>
	<div>
		<h1>
			PW :
			<%=pw%></h1>
	</div>
	<div>
		<h2>
			<%=sentence%>
		</h2>
	</div>














</body>
</html>