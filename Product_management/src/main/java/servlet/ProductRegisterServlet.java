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

import model.dao.CategoryDAO;
import model.dao.ProductDAO;
import model.entity.CategoryBean;
import model.entity.ProductBean;

//商品登録の処理を担当するサーブレット
@WebServlet("/ProductRegisterServlet")
public class ProductRegisterServlet extends HttpServlet {
	// 商品登録フォームを表示する処理
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			CategoryDAO dao = new CategoryDAO();
			List<CategoryBean> categoryList = dao.selectAll();
			// 取得したカテゴリ一覧をリクエストに保存
			request.setAttribute("categoryList", categoryList);
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		//商品登録フォームに画面を移動
		RequestDispatcher dispatcher = request.getRequestDispatcher("/product-register.jsp");
		dispatcher.forward(request, response);
	}

	//商品登録の処理
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		// フォームから送られてきた値を取得
		String name = request.getParameter("name");
		int price = Integer.parseInt(request.getParameter("price"));
		int stock = Integer.parseInt(request.getParameter("stock"));
		int categoryId = Integer.parseInt(request.getParameter("categoryId"));

		// 入力チェック（価格・在庫数がマイナスではないか確認）
		if (price < 0 || stock < 0) {
			String error = "価格と在庫数は0以上の数値を入力してください。";
			request.setAttribute("error", error);

			try {
				// カテゴリ一覧再取得
				CategoryDAO dao = new CategoryDAO();
				List<CategoryBean> categoryList = dao.selectAll();
				request.setAttribute("categoryList", categoryList);
			} catch (SQLException | ClassNotFoundException e) {
				e.printStackTrace();
			}
			// エラー時はフォームに戻す
			RequestDispatcher dispatcher = request.getRequestDispatcher("/product-register.jsp");
			dispatcher.forward(request, response);
			return;
		}
		// 正常処理
		ProductBean product = new ProductBean();
		product.setName(name);
		product.setPrice(price);
		product.setStock(stock);

		CategoryBean category = new CategoryBean();
		category.setCategory_Id(categoryId);
		product.setCategory(category);

		try {
			ProductDAO dao = new ProductDAO();
			dao.register(product);
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		// 登録が終わったら商品一覧画面に移動（リダイレクト）
		response.sendRedirect("ProductListServlet");
	}

}
