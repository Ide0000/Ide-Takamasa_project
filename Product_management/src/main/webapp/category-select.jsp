<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.entity.CategoryBean"%>

<%
List<CategoryBean> categoryList = (List<CategoryBean>) request.getAttribute("categoryList");
%>

<html>
<head>
<title>カテゴリ選択</title>
</head>
<body>
	<h2>カテゴリを選択してください</h2>
	<form action="CategoryListServlet" method="get">
		<select name="category_Id" required>
			<option value="">--カテゴリを選択--</option>
			<%
			for (CategoryBean category : categoryList) {
			%>
			<option value="<%=category.getCategory_Id()%>"><%=category.getCategory_Name()%></option>
			<%
			}
			%>
		</select> <input type="submit" value="表示">
	</form>

	<p>
		<a href="product-list.jsp">商品表示メニューに戻る</a>
	</p>
</body>
</html>
