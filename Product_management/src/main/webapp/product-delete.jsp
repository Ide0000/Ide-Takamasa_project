<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="model.entity.ProductBean" %>

<%
  ProductBean product = (ProductBean) request.getAttribute("product");
%>

<html>
<head><title>削除確認</title></head>
<body>
  <h2>本当に削除しますか？</h2>

  <p>商品名: <%= product.getName() %></p>
  <p>価格: <%= product.getPrice() %></p>
  <p>在庫数: <%= product.getStock() %></p>

  <form action="ProductDeleteServlet" method="post">
    <input type="hidden" name="id" value="<%= product.getId() %>">
    <input type="submit" value="はい（削除）">
  </form>

  <form action="ProductListServlet" method="get">
    <input type="submit" value="いいえ（削除しない）">
  </form>
</body>
</html>
