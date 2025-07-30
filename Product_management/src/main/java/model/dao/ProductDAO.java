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

	//商品を削除するメソッド
	public boolean delete(int id) throws SQLException, ClassNotFoundException {
		// 削除用のSQL
		String sql = "DELETE FROM products WHERE id = ?";

		try (Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			pstmt.setInt(1, id);
			//SQLを実行し、削除した件数を取得
			int result = pstmt.executeUpdate();
			// 1件削除された場合は true を返す（削除成功）、それ以外は false（削除失敗）
			return result == 1;
		}
	}

	//商品削除や商品編集の確認をするメソッド
	public ProductBean productConfilm(int id) throws SQLException, ClassNotFoundException {
		// 商品IDに基づいて商品情報を取得するSQL
		String sql = "SELECT id, name, price, stock FROM products WHERE id = ?";

		try (Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			pstmt.setInt(1, id);

			try (ResultSet rs = pstmt.executeQuery()) {
				// レコードが存在する場合（商品が見つかった場合）
				if (rs.next()) {
					ProductBean product = new ProductBean();
					product.setId(rs.getInt("id")); // 商品ID
					product.setName(rs.getString("name")); // 商品名
					product.setPrice(rs.getInt("price")); // 価格
					product.setStock(rs.getInt("stock")); // 在庫数
					product.setCategory(null); // カテゴリ不要なので nullをセット

					return product;
				}

			}
		}
		// レコードが存在しない場合（該当商品がない場合）は null を返す
		return null;
	}

	//商品を編集するメソッド
	public void update(ProductBean product) throws SQLException, ClassNotFoundException {
		//商品編集用のSQL
		String sql = "UPDATE products SET name=?, price=?, stock=?, category_id=? WHERE id=?";

		try (Connection con = ConnectionManager.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)) {
			pstmt.setString(1, product.getName());
			pstmt.setInt(2, product.getPrice());
			pstmt.setInt(3, product.getStock());
			pstmt.setInt(4, product.getCategory().getCategory_Id());
			pstmt.setInt(5, product.getId());
			// SQLを実行（データベースに登録）
			pstmt.executeUpdate();
		}
	}

}
