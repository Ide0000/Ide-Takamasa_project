package servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.dao.ProductDAO;
import model.entity.ProductBean;

//商品削除の確認と削除処理を担当するサーブレット
@WebServlet("/ProductDeleteServlet")
public class ProductDeleteServlet extends HttpServlet {
	String url = null;

	//削除確認画面を表示する処理
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));

		try {
			ProductDAO dao = new ProductDAO();
			ProductBean product = dao.productConfilm(id);

			if (product != null) {
				// 商品が存在する場合、JSPに商品情報を渡す
				request.setAttribute("product", product);
				url = "product-delete.jsp";
			} else {
				// 商品が存在しない場合、エラーメッセージを設定
				request.setAttribute("error", "指定された商品は存在しません。");
				url = "product-list-result.jsp";
			}
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		// 指定されたURLにフォワード
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}

	//削除処理
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));

		try {
			ProductDAO dao = new ProductDAO();
			boolean success = dao.delete(id);

			if (success) {
				// 削除成功時、商品一覧を再表示（リダイレクト）
				response.sendRedirect("ProductListServlet");
				return;
			} else {
				// 削除失敗時、エラーメッセージを設定
				request.setAttribute("error", "削除に失敗しました。");
				url = "product-list-result.jsp";

			}
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		// 指定されたURLにフォワード
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}
}
