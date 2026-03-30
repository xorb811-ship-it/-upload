<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

<%--이름 : <%=stu1.getName()%> , <%=request.getParameter("n")%><br>--%>
<%--중간 : <%=stu1.getMid()%>  <br>--%>
<%--기말 : <%=stu1.getLast()%> <br>--%>
<%--평점 : <%=stu1.getAvg()%> <br>--%>
<%--등급 : <%=stu1.getGrade()%> <br>--%>


<%--
.jsp 파일에 자바를 쓰는 경우
 - 값 읽으려고
  - 조건문, 반복문
  -출력형식때문에 String.format

  EL (Expression Langugae)
  -값 읽을 때
  -연산자 사용가능
  -값이 없으면 넘어감
  -import 필요 없음

  EL - parameter 읽기 ${param.이름}
     - attribute 읽기 : ${애트리뷰트이름}
     - object 읽기 : {이름.멤버변수}

     기본형[] or ArrayList<> : ${이름[인덱스]}
     객체[] : ${이름[인덱스].멤버변수}
--%>


<hr>
이름 :${param.n} <br>
중간 : ${param.m} <br>
기말 : ${s1.last} <br>
평점 : ${s1.avg} <br>
등급 : ${s1.grade} <br>

<hr>
a : ${a} <br>
b : ${b} <br>
c : ${c[0]} ${c[1]} ${c[2]} <br>

<hr>
객체배열(학생) : ${ss[0]} , ${ss} <br>
학생2의 정보 <br>
이름 :${ss[1].name} <br>
중간 : ${ss[1].mid} <br>
기말 : ${ss[1].last} <br>
평점 : ${ss[1].avg} <br>
등급 : ${ss[1].grade} <br>
<hr>
sss : ${sss}
<br>
${sss[1].name} + ${sss[1].grade}
<br>
${sss[3].name} + ${sss[3].avg} +${sss[3].grade}


</body>
</html>
