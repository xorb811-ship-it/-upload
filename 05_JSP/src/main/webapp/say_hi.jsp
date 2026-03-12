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
String age = request.getParameter("age");
int ageInt = Integer.parseInt(age);
String result = "";

if (ageInt >= 20 ){
	result ="hello!";
} else {
	result ="hi";
}

%>

<h1><%=result %></h1>

</body>
</html>