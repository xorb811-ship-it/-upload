<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>냥냥 BMI 측정기</title>

</head>
<body>

<div class="container">
  <form action="bmi" method="post" enctype="multipart/form-data">
    <div class="title">냥냥 BMI 검사</div>

    <div class="input-group">
      <span>이름</span>
      <input name="name" placeholder="이름냥?">
    </div>

    <div class="input-group">
      <span>키(cm)</span>
      <input name="height" placeholder="180">
    </div>

    <div class="input-group">
      <span>체중(kg)</span>
      <input name="weight" placeholder="70">
    </div>

    <div class="input-group">
      <span>사진</span>
      <input name="pic" type="file">
    </div>

    <div>
      <button type="submit" class="btn-submit">계산해봐냥! 🐾</button>
    </div>
  </form>
</div>

</body>
</html>