<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<table border="1" width="300">
    <tr>
        <td>name</td>
        <td>age</td>
    </tr>
    <c:forEach items="${humans}" var="manAndWoman">
        <tr>
            <td> ${manAndWoman.name}</td>
            <td> ${manAndWoman.age}</td>
            <td><button>삭제</button></td>
        </tr>
    </c:forEach>
</table>


</body>
</html>
