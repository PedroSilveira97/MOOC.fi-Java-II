import java.util.Scanner;

public class Store {

	private Warehouse warehouse;
	private Scanner scanner;

	public Store(Warehouse warehouse, Scanner scanner) {
		this.warehouse = warehouse;
		this.scanner = scanner;
	}

	public void shop(String costumer) {
		ShoppingCart cart = new ShoppingCart();
		System.out.println("Welcome to the store, " + costumer);
		System.out.println("Our selection");
		System.out.println(warehouse.products());
		while (true) {
			String product = this.scanner.nextLine();
			if (product.isEmpty())
				break;
			else if (this.warehouse.stock(product) > 0) {
				cart.add(product, warehouse.price(product));
				this.warehouse.take(product);
			}
		}
		System.out.println("your shopping cart contents: ");
		cart.print();
		System.out.println("total: " + cart.price());
	}

}
