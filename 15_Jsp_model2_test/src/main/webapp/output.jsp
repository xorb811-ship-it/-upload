<%@ page import="com.tk.test.Information" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    Information info2 = (Information) request.getAttribute("info");

%>

<div>회원정보확인</div>
<div>이름 : <%= info2.getName()%></div>
<div>나이 : <%= info2.getAge()%></div>
<div>성별 : <%= info2.getGender()%></div>
<div>관심사 : <%= info2.getInterest()%></div>




</body>
</html>
