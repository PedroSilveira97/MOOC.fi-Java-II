import java.util.List;
import java.util.ArrayList;

public class ShoppingCart {

	private List<Item> list;

	public ShoppingCart() {
		this.list = new ArrayList<>();
	}

	public void add(String product, int price) {
		int index = 0;
		while (index < this.list.size()) {
			Item current = this.list.get(index);
			if (current.toString().startsWith(product + ": ")) {
				current.increaseQuantity();
				return;
			}
			index++;
		}
		this.list.add(new Item(product, 1, price));
	}

	public int price() {
		int total = 0;
		int index = 0;
		while (index < list.size()) {
			total = total + list.get(index).price();
			index++;
		}
		return total;
	}

	public void print() {
		int index = 0;
		while (index < this.list.size()) {
			System.out.println(list.get(index).toString());
			index++;
		}
	}

}
