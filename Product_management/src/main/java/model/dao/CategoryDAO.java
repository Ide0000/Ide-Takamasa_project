package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.entity.CategoryBean;
//カテゴリ一覧を取得するメソッド
public class CategoryDAO {
	public List<CategoryBean> selectAll() throws SQLException, ClassNotFoundException {
		List<CategoryBean> categoryList = new ArrayList<>();

		String sql = "SELECT * FROM categories";

		try (Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {
				CategoryBean category = new CategoryBean();
				category.setCategory_Id(rs.getInt("id"));
				category.setCategory_Name(rs.getString("category_name"));
				categoryList.add(category);
			}
		}

		return categoryList;
	}
}
