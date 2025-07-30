<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.entity.ProductBean"%>
<%@ page import="model.entity.CategoryBean"%>
<%
ProductBean product = (ProductBean) request.getAttribute("product");
List<CategoryBean> categories = (List<CategoryBean>) request.getAttribute("categories");
%>
<html>
<head>
<title>商品編集</title>
</head>
<body>
	<h2>商品編集</h2>
	<p style="color: red">${error}</p>
	<form action="ProductUpdateServlet" method="post">
		<input type="hidden" name="id" value="<%=product.getId()%>">

		商品名: <input type="text" name="name" value="<%=product.getName()%>"><br>
		価格: <input type="number" name="price" value="<%=product.getPrice()%>"><br>
		在庫数: <input type="number" name="stock" value="<%=product.getStock()%>"><br>
		カテゴリ: <select name="category_id">
			<%
			for (CategoryBean category : categories) {
			%>
			<option value="<%=category.getCategory_Id()%>"><%=category.getCategory_Name()%></option>
			<%
			}
			%>
		</select><br> <input type="submit" value="保存">
		<p>
			<a href="product-list.jsp">商品表示メニューに戻る</a>
		</p>
	</form>
</body>
</html>
