package product;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		ProductManager manager = new ProductManager();
		int menuNumber = 1;

		while (menuNumber != 0) {
			System.out.println("--メニュー--");
			System.out.println("1:商品追加");
			System.out.println("2:商品情報取得");
			System.out.println("3:商品検索");
			System.out.println("4:商品全て表示");
			System.out.println("5:商品削除");
			System.out.println("0:終了");

			System.out.println("メニューから操作を選択してください。");
			menuNumber = Integer.parseInt(scan.nextLine());

			switch (menuNumber) {
			//商品登録
			case 1 -> {
				try {
					System.out.println("商品IDを入力してください:");
					int productId = Integer.parseInt(scan.nextLine());
					System.out.println("入力された商品ID:" + productId);
					System.out.println("商品名を入力してください:");
					String productName = scan.nextLine();
					System.out.println("入力された商品名:" + productName);
					//名前の入力 空文字チェック
					if (productName.trim().isEmpty()) {
						System.out.println("無効な入力です。入力された商品名：" + productName);
						throw new Exception("無効な入力です。商品名を正しく入力してください。");
					}

					System.out.println("価格を入力してください:");
					int productPrice = Integer.parseInt(scan.nextLine());
					System.out.println("入力された価格:" + productPrice);
					//価格の入力　負の数　チェック（価格は０以上の数値を入力）
					if (productPrice < 0) {
						System.out.println("無効な入力です。入力された価格：" + productPrice);
						throw new Exception("無効な入力です。価格を正しく入力してください。");
					}

					System.out.println("在庫数を入力してください:");
					int productStock = Integer.parseInt(scan.nextLine());
					System.out.println("入力された在庫数:" + productStock);
					//在庫数の入力　負の数　チェック（在庫数は０以上の数値を入力）
					if (productStock < 0) {
						System.out.println("無効な入力です。入力された在庫数：" + productStock);
						throw new Exception("無効な入力です。在庫数を正しく入力してください。");
					}
					Product product = new Product(productId, productName, productPrice, productStock);
					manager.addProduct(product);
					System.out.println("Product: id=" + productId + ", name=" + productName + ", price=" + productPrice
							+ ", stock=" + productStock + "を登録しました。");
				} catch (Exception e) {
					//入力に問題があれば例外の表示
					e.printStackTrace();
				}
			}
			//商品情報取得 （商品情報を名前の完全一致で取得）
			case 2 -> {
				System.out.println("商品情報を取得する商品名を入力してください:");
				String productName = scan.nextLine();
				manager.getProductByName(productName);

			}
			//商品検索（商品情報を名前の部分一致で取得）
			case 3 -> {
				System.out.println("検索する商品名を入力してください:");
				String productName = scan.nextLine();
				manager.searchProductByNameContains(productName);
			}
			//商品を全て表示
			case 4 -> {
				System.out.println("商品を全て表示します");
				manager.displayAll();
			}
			//商品削除
			case 5 -> {
				System.out.println("削除する商品のIDを入力してください:");
				int productId = Integer.parseInt(scan.nextLine());
				manager.removeProduct(productId);
			}
			//終了
			case 0 -> {
				System.out.println("終了します");
				scan.close();
			}
			}
		}
	}
}
