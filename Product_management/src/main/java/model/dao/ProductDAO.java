package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.entity.CategoryBean;
import model.entity.ProductBean;

public class ProductDAO {

	// 全商品の一覧を取得するメソッド
	public List<ProductBean> selectAll() throws SQLException, ClassNotFoundException {
		List<ProductBean> productList = new ArrayList<>();
		// SQL文（商品とそのカテゴリ名を取得する）
		String sql = "SELECT p.id, p.name, p.price, p.stock, " +
				"c.id AS category_id, c.category_name AS category_name " +
				"FROM products p " +
				"JOIN categories c ON p.category_id = c.id";

		try (Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {
				ProductBean product = new ProductBean();
				product.setId(rs.getInt("id"));//商品ID
				product.setName(rs.getString("name"));//商品名
				product.setPrice(rs.getInt("price"));//価格
				product.setStock(rs.getInt("stock"));//在庫数

				// カテゴリ情報をセット
				CategoryBean category = new CategoryBean();
				category.setCategory_Id(rs.getInt("category_id"));//カテゴリID
				category.setCategory_Name(rs.getString("category_name"));//カテゴリ名
				// 商品にカテゴリ情報を紐づける
				product.setCategory(category);
				// 商品をリストに追加
				productList.add(product);
			}
		}
		return productList;
	}

	// 指定されたカテゴリの商品だけを取り出すメソッド
	public List<ProductBean> selectCategory(int categoryId) throws SQLException, ClassNotFoundException {
		List<ProductBean> productList = new ArrayList<>();
		// 指定されたカテゴリの商品だけを取得するSQL
		String sql = "SELECT p.id, p.name, p.price, p.stock, c.id AS category_id, c.category_name " +
				"FROM products p " +
				"JOIN categories c ON p.category_id = c.id " +
				"WHERE c.id = ?";
		try (Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)) {
			pstmt.setInt(1, categoryId);
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					ProductBean product = new ProductBean();
					product.setId(rs.getInt("id"));
					product.setName(rs.getString("name"));
					product.setPrice(rs.getInt("price"));
					product.setStock(rs.getInt("stock"));

					CategoryBean category = new CategoryBean();
					category.setCategory_Id(rs.getInt("category_id"));
					category.setCategory_Name(rs.getString("category_name"));
					product.setCategory(category);

					productList.add(product);
				}
			}
		}
		return productList;
	}

	/// 新しい商品を登録するメソッド
	public void register(ProductBean product) throws SQLException, ClassNotFoundException {
		// 登録用のSQL
		String sql = "INSERT INTO products (name, price, stock, category_id) VALUES (?, ?, ?, ?)";

		try (Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			pstmt.setString(1, product.getName());
			pstmt.setInt(2, product.getPrice());
			pstmt.setInt(3, product.getStock());
			pstmt.setInt(4, product.getCategory().getCategory_Id());
			// SQLを実行（データベースに登録）
			pstmt.executeUpdate();
		}
	}
}
