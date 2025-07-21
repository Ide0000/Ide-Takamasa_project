package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.dao.ProductDAO;
import model.entity.ProductBean;
//全商品一覧の表示を担当するサーブレット
@WebServlet("/ProductListServlet")
public class ProductListServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<ProductBean> productList = null;

		// 商品DAOを使って全商品を取得
		ProductDAO dao = new ProductDAO();
		try {
			productList = dao.selectAll();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		// リクエストスコープに商品リストを格納
		request.setAttribute("productList", productList);

		// 商品表示一覧の表示画面へ
		RequestDispatcher dispatcher = request.getRequestDispatcher("/product-list-result.jsp");
		dispatcher.forward(request, response);
	}
}
