<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<form action="hello-servlet">
    <div>
        관심사 리스트
    </div>
    <div>
        회원 이름: <input type="text" name="name" >
    </div>
    <div>
        나이 : <input type="text" name="age">
    </div>
    <div>
        성별 : <label > <input name="gender" type="radio" value="man">남 </label>
         <label > <input  name="gender" type="radio" value="woman">여 </label>
    </div>
    <div>
        <label > <input name="inter" type="checkbox" value="exercise"> 운동 </label>
        <label > <input  name="inter" type="checkbox" value="cooking"> 요리 </label>
        <label > <input name="inter" type="checkbox" value="program">  개발 </label>
<%--        <input type="checkbox"> 운동--%>
<%--        <input type="checkbox"> 요리--%>
<%--        <input type="checkbox"> 개발--%>
    </div>

    <div>
        <button>확인</button>
    </div>
</form>

</body>
</html>