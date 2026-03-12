<%@page import="java.util.HashMap"%>
<%@page import="java.util.Map"%>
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
	String[] sport = request.getParameterValues("inter");
	String result = "";

	if (sport != null) {
		// 여기 foreach
	/* 	for (String ss : sport) {
			result += ss + " ";
			
		} */
	
		//여기는 for
 	for (int i = 0; i < sport.length; i++) {
			String spoArray = sport[i];
			result += spoArray + " ";
		} 
	} else {
		result = "no exercise";
	}
	
	String korResult = "";
	for(String ss : sport){
		switch(ss){
		case "soccer" : 
			korResult += "축구";
			break;
		case "baseball":
			korResult += "농구";
			break;
		case "bedminton" :
			korResult += "배트민턴";
			break;
		}
	}
	
	%>

	<h1>당신이 선택한 스포츠는 ~~</h1>
	<h1><%=result%></h1>
	<h1><%= korResult %></h1>
	<h1>입니다~</h1>
	<br>
	
	
	
	
	<hr>
	version2.
	<%
	Map<String, String> vals = new HashMap();
	vals.put("soccer", "축구");
	vals.put("baseball", "농구");
	vals.put("bedminton", "배드민턴");
	for(String s : sport){%>
	<h1><%=vals.get(s) %></h1>
	<%} %>
	
		
	
	

	
	
	
	
	
	
	
	
	
	

</body>
</html>