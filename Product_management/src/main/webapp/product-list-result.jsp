<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.entity.ProductBean"%>
<%@ page import="model.entity.CategoryBean"%>

<%
List<ProductBean> productList = (List<ProductBean>) request.getAttribute("productList");
%>

<html>
<head>
<title>商品一覧</title>
</head>
<body>
	<h2>商品一覧</h2>
	<p style="color: red">${error}</p>
	<table border="1">
		<tr>
			<th>ID</th>
			<th>商品名</th>
			<th>価格</th>
			<th>在庫数</th>
			<th>カテゴリ名</th>
			<th>削除ボタン</th>
			<th>編集ボタン</th>
		</tr>

		<%
		for (ProductBean product : productList) {
		%>
		<tr>
			<td><%=product.getId()%></td>
			<td><%=product.getName()%></td>
			<td><%=product.getPrice()%></td>
			<td><%=product.getStock()%></td>
			<td><%=product.getCategory().getCategory_Name()%></td>
			<td>
				<form action="ProductDeleteServlet" method="get">
					<input type="hidden" name="id" value="<%=product.getId()%>">
					<input type="submit" value="削除">
				</form>
			</td>
			<td>
				<form action="ProductUpdateServlet" method="get">
					<input type="hidden" name="id" value="<%=product.getId()%>">
					<input type="submit" value="編集">
				</form>
			</td>
		</tr>
		<%
		}
		%>
	</table>
	<br>

	<form action="ProductRegisterServlet" method="get">
		<input type="submit" value="商品登録をする">
	</form>

	<p>
		<a href="product-list.jsp">商品表示メニューに戻る</a>
	</p>
</body>
</html>
