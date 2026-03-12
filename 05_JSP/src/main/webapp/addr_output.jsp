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
String addr = request.getParameter("addr");
String result = "";

if(addr.equals("seoul")){
	result = "your address is seoul";
	
} else if(addr.equals("kj")){
	result = "your address is kj";
} else if(addr.equals("busan")){
	result = "your address is busan";
}
%>

<h1><%=result %></h1>
</body>
</html>