<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
* 기본 배경 설정 */
body {
    margin: 0;
    padding: 0;
    background-color: #f0f2f5;
    font-family: 'Malgun Gothic', sans-serif;
}

/* 폼을 감싸는 div .a를 중앙 정렬 컨테이너로 만듭니다 */
.a {
    width: 100vw;
    height: 100vh;
    display: flex;             /* Flexbox 활성화 */
    justify-content: center;    /* 가로 중앙 정렬 */
    align-items: center;        /* 세로 중앙 정렬 */
}

/* 결과 컨테이너 (부모) */
.container {
    width: 350px;
    padding: 40px 20px;
    border-radius: 20px;
    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
    
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    transition: background-color 0.5s;
}

/* 내부 공통 박스 스타일 */
.inner-box {
    width: 80%;
    background-color: rgba(255, 255, 255, 0.9);
    color: #333;
    padding: 10px;
    margin-bottom: 15px;
    border-radius: 10px;
    font-size: 20px;
    font-weight: bold;
    text-align: center;
}

/* 화살표 스타일 */
.inner-box.arrow {
    background-color: transparent;
    color: white;
    font-size: 30px;
    margin: 0;
}

/* 버튼 스타일 */
button.inner-box {
    background-color: #333;
    color: white;
    border: none;
    cursor: pointer;
    margin-top: 10px;
    transition: transform 0.2s;
}

button.inner-box:hover {
    transform: scale(1.05);
    background-color: #555;
}
</style>


</head>
<body>
		<% 
		//  값 받기
		
		double val = Double.parseDouble(request.getParameter("value"));
		String unit = request.getParameter("unit");
		String unitDisplay = "";
		double valTransted = 0;
		String unitTransted ="";
		String color = "";
		
		if(unit.equals("length")){
			valTransted = val/ 2.54;
			unitTransted = "inch";
			unitDisplay = "cm";
			color = "purple";
		}else if(unit.equals("width")){
			valTransted = val * 0.3025;
			unitTransted = "평";
			unitDisplay = "m^2";
			color = "pink";

		}else if(unit.equals("temp")){
			valTransted = val*1.8 +32;
			unitTransted = "C";
			unitDisplay = "F";
			color = "green";

		}else if(unit.equals("distance")){
			valTransted = val * 0.62137;
			unitTransted = "km/h";
			unitDisplay = "mi/h";
			color = "yellow";

		}
		
		String formattedVal = String.format("%.1f", valTransted);
		%>
		
		<div class="a">
		<form class="container" action="trans.html" style="background-color: <%=color %>">
		<div class="inner-box" style="width: 250px; background-color: white;" >변환결과</div>
		<div class="inner-box"><%=val %> <%= unitDisplay %></div>
		<div class="inner-box" style="background-color: none">↓</div>
		<div class="inner-box"><%=formattedVal %> <%=unitTransted %></div>
		<button class="inner-box" style="width: 250px">돌아가기</button>
		</form>
		
		
		</div>
</body>
</html>