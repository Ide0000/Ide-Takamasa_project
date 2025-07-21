<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.entity.CategoryBean"%>

<html>
<head>
<title>商品表示メニュー</title>
</head>
<body>
	<h2>商品表示メニュー</h2>
	<form action="ProductListServlet" method="get">
		<input type="submit" value="全商品を表示">
	</form>
	<br>
	<form action="CategorySelectServlet" method="get">
		<input type="submit" value="カテゴリ選択画面へ">
	</form>
	<br>
		<a href="menu.jsp">メニューに戻る</a>
</body>
</html>

