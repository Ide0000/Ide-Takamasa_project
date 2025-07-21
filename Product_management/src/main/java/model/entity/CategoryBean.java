package model.entity;

import java.io.Serializable;

//カテゴリ情報を保持するクラス
public class CategoryBean implements Serializable {
	private int category_Id; //カテゴリID
	private String category_Name; //カテゴリ名

	public CategoryBean() {
	}

	public CategoryBean(int category_Id, String category_Name) {
		this.category_Id = category_Id;
		this.category_Name = category_Name;
	}

	public int getCategory_Id() {
		return category_Id;
	}

	public void setCategory_Id(int category_Id) {
		this.category_Id = category_Id;
	}

	public String getCategory_Name() {
		return category_Name;
	}

	public void setCategory_Name(String category_Name) {
		this.category_Name = category_Name;
	}
}
