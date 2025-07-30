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
import model.entity.CategoryBean;

//カテゴリ一覧表示の処理を担当するサーブレット
@WebServlet("/CategorySelectServlet")
public class CategorySelectServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		CategoryDAO dao = new CategoryDAO();
		try {
			List<CategoryBean> categoryList = dao.selectAll();
			request.setAttribute("categoryList", categoryList);
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		// カテゴリを選択する画面へ
		RequestDispatcher dispatcher = request.getRequestDispatcher("/category-select.jsp");
		dispatcher.forward(request, response);
	}
}
