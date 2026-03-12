<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<style type="text/css">
h2 {
	color: red;
}


</style>
</head>
<body>

	<%
// 값 받기

String id = request.getParameter("id");
String pw = request.getParameter("pw");

%>

	<h1>
		ID :
		<%=id%></h1>
	<h1>
		PW :
		<%=pw%></h1>


	<%
	if (id.equals("tk")) {
		if (pw.equals("tk1004")) {
	%>
	<h2>login success!</h2>
	<%
	} else {
	%>
	<h2>login fail!</h2>
	<%
	}
	} else {
	%>
	<h2>not exist !</h2>
	<%
	}
	%>


</body>
</html>