package product;

import java.util.ArrayList;
import java.util.List;

public class ProductManager {
	private List<Product> products = new ArrayList<>();

	public ProductManager() {

	}

	// 商品を追加
	public void addProduct(Product product) {
		products.add(product);
	}

	// IDで商品を削除
	public void removeProduct(int id) {
		Product target = null;

		// 指定IDの商品を商品リストから探す
		for (Product product : products) {
			if (product.getId() == id) {
				target = product;
				break;
			}
		}
		// 見つかった場合削除
		if (target != null) {
			products.remove(target);
			System.out.println("商品IDが" + target.getId() + "の商品を削除しました");
		} else {
			System.out.println("指定されたIDの商品は存在しません。");
		}
	}

	// 名前で商品を検索
	public void getProductByName(String name) {
		boolean productFound = false; //商品が見つかるかの判定
		for (Product product : products) {
			if (product.getName().equals(name)) {
				System.out.println("取得した商品は、" + product + "です。");
				productFound = true;
			}

		}
		//商品が１件も見つからなかった場合
		if (!productFound) {
			System.out.println("該当する商品が見つかりません。");
		}

	}

	// 名前で商品を検索（部分一致）
	public void searchProductByNameContains(String name) {
		for (Product product : products) {
			if (product.getName().contains(name)) {
				System.out.println(product);
			}
		}

	}

	// productsに格納されている全商品を表示
	public void displayAll() {
		if (products.isEmpty()) {
			System.out.println("商品はありません。");
		} else {
			for (Product product : products) {
				System.out.println(product);
			}
		}
	}

}
