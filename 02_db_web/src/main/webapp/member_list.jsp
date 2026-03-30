<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="index.css">
    <script>
        function deleteMember(nooo) {
            let ok = confirm("really?");
            if (ok) {
                location.href = 'del?num=' + nooo;
            }

        }

        function updateMemberName(nnn, naame) {
            let name = prompt('Do you want to edit?', naame);

            if (name != "" && naame != null) {
            location.href = 'update?num=' + nnn + '&name=' + name;
            alert("수정이 완료됐습니다!");
            }else {
                alert("변경하실 이름을 입력해주세요!")
            }
        }
    </script>
</head>
<body>
<div class="all-wrapper">
    <div class="wrapper">
        <div class="m-name">Name</div>
        <div class="m-age">Age</div>
    </div>

    <c:forEach items="${members}" var="m">
        <div class="wrapper">
            <div class="m-name"><span onclick="updateMemberName(${m.no},'${m.name}')"> ${m.name} </span></div>
            <div class="m-age">${m.age}</div>
            <div>
                <button onclick="deleteMember(${m.no})"> del</button>
            </div>
        </div>
    </c:forEach>
    <div class="wrapper">
        <button onclick="location.href='index.jsp'">홈으로</button>
    </div>
</div>
</body>
</html>
