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

//カテゴリを指定して商品一覧を表示を担当するサーブレット
@WebServlet("/CategoryListServlet")
public class CategoryListServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int category_Id = Integer.parseInt(request.getParameter("category_Id"));

		ProductDAO dao = new ProductDAO();
		try {
			// 指定されたカテゴリIDに一致する商品一覧を取得
			List<ProductBean> productList = dao.selectCategory(category_Id);
			// 商品一覧をリクエストスコープにセット
			request.setAttribute("productList", productList);
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		// 選んだカテゴリの商品一覧結果を表示する画面へ
		RequestDispatcher dispatcher = request.getRequestDispatcher("/category-list-result.jsp");
		dispatcher.forward(request, response);
	}
}
