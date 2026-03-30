<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<%--
.jsp 자바 쓰는 경우
- 값 읽으려고 : EL로 해결
------------------------
- 조건문 반복문
-출력형식
-이동, 포함,
.jsp 에서만 동작.

    1. jsp 표준 액션 태그(정품)
        .jsp 에서 기본적으로 사용가능
    2.jstl (사제품)
        . 기본에 없음.
--%>

    <jsp:include page="index2.jsp"></jsp:include>
    <h1> index 1 page ~~!</h1>
<%--    <jsp:forward page="index2.jsp"></jsp:forward>--%>

</body>
</html>