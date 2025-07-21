<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.entity.CategoryBean"%>

<%
List<CategoryBean> categoryList = (List<CategoryBean>) request.getAttribute("categoryList");
%>

<html>
<head>
<title>商品登録</title>
</head>
<body>
	<h2>商品登録フォーム</h2>
	<form action="ProductRegisterServlet" method="post">

		<%
		String error = (String) request.getAttribute("error");
		if (error != null && !error.isEmpty()) {
		%>
		<p style="color: red;"><%=error%></p>
		<%
		}
		%>
		<label>商品名：</label> <input type="text" name="name" required><br>
		<br> <label>価格：</label> <input type="number" name="price"
			required><br> <br> <label>在庫数：</label> <input
			type="number" name="stock" required><br> <br> <label>カテゴリ：</label>
		<select name="categoryId" required>
			<option value="">--カテゴリを選択--</option>
			<%
			for (CategoryBean category : categoryList) {
			%>
			<option value="<%=category.getCategory_Id()%>"><%=category.getCategory_Name()%></option>
			<%
			}
			%>
		</select><br> <br> <input type="submit" value="登録">
	</form>

	<p>
		<a href="product-list.jsp">商品表示メニューに戻る</a>
	</p>
</body>
</html>
