<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
    <link rel="stylesheet" href="index.css">
</head>
<body>
<div class="add-res">
    <form action="show" method="POST" enctype="multipart/form-data">
        <input type="text" name="name" placeholder="name"> <br>
        <input type="text" name="place" placeholder="place"> <br>
        <input type="file" name="img"> <br>
        <button>Add</button>
    </form>

</div>


<hr>

<div class="res-wrap">
    <c:forEach items="${restaurants}" var="r">
        <div class="res-card">
            <div style="position: relative">
                <c:if test="${r.img eq 'default'}">
                    ${r.img} <img src="staticResource/gibon.jpg">
                </c:if>
                <c:if test="${r.img ne 'default'}">
                    <img src="upload/${r.img}">
                </c:if>
<%--                    <img src="upload/${r.img}">--%>
                <button onclick="delRes('${r.no}')" style="position: absolute; top: 0; right: 0"> x</button>
            </div>
            <div>${r.name}
                <button onclick="upResName('${r.no}','${r.name}')">이름변경</button>
            </div>
            <div>${r.place}</div>
        </div>
    </c:forEach>
</div>

<script>
    function delRes(nooo) {
        let ok = confirm("Are you sure you want to delete?")
        if (ok) {
            location.href = 'del?no=' + nooo;
        }
    }

    function upResName(nn, nameee) {
        let name = prompt("edit name?", nameee);
        if (name != "" && name != null) {
            location.href = 'up?pk=' + nn + '&n=' + name;
        }
    }
</script>

</body>
</html>