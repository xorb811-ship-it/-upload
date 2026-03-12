<%@page import="com.oreilly.servlet.multipart.DefaultFileRenamePolicy"%>
<%@page import="com.oreilly.servlet.MultipartRequest"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<style>
/* 1. 배경 및 기본 폰트 (입력창과 동일) */
body {
	background-color: #fff5e6;
	font-family: 'Malgun Gothic', sans-serif;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
}

/* 2. 메인 카드 박스 (고양이 귀 포함) */
.container {
	background-color: white;
	padding: 40px 30px;
	border-radius: 50px;
	box-shadow: 0 10px 0 #ffcc80;
	width: 350px;
	position: relative;
	border: 4px solid #ffb347;
	text-align: center;
}

/* 고양이 귀 디자인 */
.container::before, .container::after {
	content: "";
	position: absolute;
	top: -30px;
	width: 50px;
	height: 50px;
	background-color: #ffb347;
	border-radius: 10px;
	z-index: -1;
}

.container::before {
	left: 40px;
	transform: rotate(-15deg);
}

.container::after {
	right: 40px;
	transform: rotate(15deg);
}

.title {
	font-size: 26px;
	font-weight: bold;
	color: #e67e22;
	margin-bottom: 25px;
}

/* 3. 결과 데이터 레이아웃 */
.result-row {
	display: flex;
	justify-content: space-between;
	padding: 10px 15px;
	border-bottom: 1px dashed #ffd180;
	margin-bottom: 5px;
}

.result-row:last-of-type {
	border-bottom: none;
}

.label {
	font-weight: bold;
	color: #d35400;
}

.value {
	color: #333;
	font-weight: bold;
}

/* 4. BMI 지수와 상태 강조 */
.bmi-score {
	background-color: #fff9f0;
	padding: 20px;
	border-radius: 25px;
	margin: 20px 0;
	border: 2px solid #ffe0b2;
}

.bmi-value {
	font-size: 40px;
	color: #ff8a80; /* 발바닥 젤리 핑크 */
	display: block;
	margin-bottom: 5px;
}

.status-text {
	font-size: 20px;
	color: #e67e22;
	background: #ffe0b2;
	padding: 5px 15px;
	border-radius: 15px;
}

/* 5. 다시하기 버튼 (입력창과 동일한 젤리 버튼) */
.btn-retry {
	width: 100%;
	background-color: #ff8a80;
	color: white;
	border: none;
	padding: 15px;
	border-radius: 30px;
	font-size: 18px;
	font-weight: bold;
	cursor: pointer;
	margin-top: 20px;
	box-shadow: 0 5px 0 #e57373;
	transition: transform 0.1s;
}

.btn-retry:active {
	transform: translateY(3px);
	box-shadow: 0 2px 0 #e57373;
}
</style>
</head>
<body>





	<%
	String path = request.getServletContext().getRealPath("uploadFile");
	System.out.println(path);

	MultipartRequest mr = new MultipartRequest(request, path, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());

	String n = mr.getParameter("name");
	Double h2 = Double.parseDouble((mr.getParameter("height")));
	Double weight = Double.parseDouble((mr.getParameter("weight")));

	String img = mr.getFilesystemName("pic");

	double height = h2 / 100.0;
	double bmi = weight / (height * height);
	String status = "고도비만";

	if (bmi < 18.5) {
		status = "저체중";
	} else if (bmi < 23) {
		status = "정상체중";
	} else if (bmi < 25) {
		status = "과체중";
	} else if (bmi < 30) {
		status = "비만";
	}

	String bmiS = String.format("%.1f", bmi);
	%>


	<div class="container">
		<div class="title">검사 완료냥! 🐾</div>
		<div>
			<div>
				<img id="img" src="uploadFile/<%=img%>"
					style="max-width: 100%; border-radius: 20px;">
			</div>
		</div>

		<div class="result-row">
			<span class="label">집사 이름</span> <span class="value"><%=n%></span>
		</div>
		<div class="result-row">
			<span class="label">키</span> <span class="value"><%=h2%> cm</span>
		</div>
		<div class="result-row">
			<span class="label">몸무게</span> <span class="value"><%=weight%>
				kg</span>
		</div>

		<div class="bmi-score">
			<span class="label">나의 BMI 지수는?</span> <span class="bmi-value"><%=bmiS%></span>
			<span class="status-text"><%=status%></span>
		</div>

		<button class="btn-retry" onclick="location.href='bmi.html'">다시
			검사하기냥! 🐾</button>
	</div>




</body>
</html>