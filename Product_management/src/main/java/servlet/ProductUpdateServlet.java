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

//商品編集の処理を担当するサーブレット
@WebServlet("/ProductUpdateServlet")
public class ProductUpdateServlet extends HttpServlet {
	String url = null;

	//商品編集情報を表示する処理
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		try {
			ProductDAO dao = new ProductDAO();
			CategoryDAO categoryDAO = new CategoryDAO();
			ProductBean product = dao.productConfilm(id);
			List<CategoryBean> categories = categoryDAO.selectAll();
			//商品編集画面に渡すデータをセット
			request.setAttribute("product", product);
			request.setAttribute("categories", categories);
			url = "product-update.jsp";
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		//指定されたURLにフォワード
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}

	//商品編集処理
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		ProductBean product = new ProductBean();
		CategoryBean category = new CategoryBean();

		try {
			int id = Integer.parseInt(request.getParameter("id"));
			String name = request.getParameter("name");
			int price = Integer.parseInt(request.getParameter("price"));
			int stock = Integer.parseInt(request.getParameter("stock"));
			int categoryId = Integer.parseInt(request.getParameter("category_id"));

			// 入力データが不正な場合のエラー表示
			if (price < 0 || stock < 0 || name.isEmpty()) {
				String error = "";
				if (name.isEmpty()) {
					error += "商品名を入力してください。<br>";
				}
				if (price < 0) {
					error += "価格は0以上を入力してください。<br>";
				}
				if (stock < 0) {
					error += "在庫数は0以上を入力してください。<br>";
				}
				//再表示のためのデータを用意
				product.setId(id);
				product.setName(name);
				product.setPrice(price);
				product.setStock(stock);
				category.setCategory_Id(categoryId);
				product.setCategory(category);
				CategoryDAO dao = new CategoryDAO();
				List<CategoryBean> categories = dao.selectAll();
				request.setAttribute("error", error);
				request.setAttribute("product", product);
				request.setAttribute("categories", categories);
				url = "product-update.jsp";
			} else {
				//正常処理（商品データ更新）
				product.setId(id);
				product.setName(name);
				product.setPrice(price);
				product.setStock(stock);
				category.setCategory_Id(categoryId);
				product.setCategory(category);
				ProductDAO dao = new ProductDAO();
				dao.update(product);
				//編集後は商品一覧ページにリダイレクト
				response.sendRedirect("ProductListServlet");
				return;
			}
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		//指定されたURLにフォワード
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}

}
