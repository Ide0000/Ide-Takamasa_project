package model.entity;

import java.io.Serializable;

public class ProductBean implements Serializable {
	private int id; // 商品ID
	private String name; // 商品名
	private int price; // 価格
	private int stock; // 在庫数
	private CategoryBean category; // カテゴリ情報

	public ProductBean() {
	}

	public ProductBean(int id, String name, int price, int stock, CategoryBean category) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.stock = stock;
		this.category = category;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public CategoryBean getCategory() {
		return category;
	}

	public void setCategory(CategoryBean category) {
		this.category = category;
	}
}
