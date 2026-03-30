<%@page import="com.oreilly.servlet.multipart.DefaultFileRenamePolicy"%>
<%@page import="com.oreilly.servlet.MultipartRequest"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

</head>
<body>

	<div class="container">
		<div class="title">검사 완료냥! 🐾</div>
		<div>
			<div>
				<img id="img" src="uploadFile/${bmi.img}"
					style="max-width: 100%; border-radius: 20px;">
			</div>
		</div>

		<div class="result-row">
			<span class="label">집사 이름</span> <span class="value">${bmi.name}</span>
		</div>
		<div class="result-row">
			<span class="label">키</span> <span class="value">${bmi.height} cm</span>
		</div>
		<div class="result-row">
			<span class="label">몸무게</span> <span class="value">${bmi.weight}
				kg</span>
		</div>

		<div class="bmi-score">
			<span class="label">나의 BMI 지수는?</span> <span class="bmi-value">${bmi.bmiS}</span>
			<span class="status-text">${bmi.status}</span>
		</div>

		<button class="btn-retry" onclick="location.href='bmi'">다시
			검사하기냥! 🐾</button>
	</div>




</body>
</html>