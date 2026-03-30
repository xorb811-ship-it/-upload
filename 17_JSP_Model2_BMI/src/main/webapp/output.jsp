<%@ page import="com.tk.mbi.Person" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="index.css">
</head>
<body>
<%
    Person person = (Person) request.getAttribute("p1");
%>

<div class="container">

    <div>당신의 결과</div>
    <div>------------------</div>
    <div class="son">
        <div >당신의 이름 :</div>
        <div><%=person.getName()%>
        </div>
    </div>
    <div class="son">
        <div>당신의 나이 :</div>
        <div><%=person.getAge()%>
        </div>
    </div>
    <div class="son">
        <div>당신의 bmi :</div>
        <div><%=person.getBmi()%>
        </div>
    </div>
    <div class="son">
        <div>당신의 상태 :</div>
        <div><%=person.getBmiResult()%>
        </div>
    </div>


</div>


</body>
</html>
