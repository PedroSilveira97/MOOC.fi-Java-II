import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Warehouse {

	private Map<String, Integer> productMap;
	private Map<String, Integer> stockMap;

	public Warehouse() {
		this.productMap = new HashMap<>();
		this.stockMap = new HashMap<>();
	}

	public void addProduct(String product, int price, int stock) {
		this.productMap.put(product, price);
		if (!this.stockMap.containsKey(product)) {
			this.stockMap.put(product, stock);
		}
		else {
			int currentStock = this.stockMap.get(product);
			currentStock = currentStock + stock;
			this.stockMap.put(product, currentStock);
		}
	}

	public int price(String product) {
		if (!this.productMap.containsKey(product))
			return -99;
		return this.productMap.get(product);
	}

	public int stock(String product) {
		if (!this.productMap.containsKey(product))
			return 0;
		return this.stockMap.get(product);
	}

	public boolean take(String product) {
		if (this.productMap.containsKey(product) && this.stockMap.get(product) > 0) {
			int updated = this.stockMap.get(product) - 1;
			this.stockMap.put(product, updated);
			return true;
		}
		return false;
	}

	public Set<String> products() {
		return new HashSet<>(this.productMap.keySet());
	}

}
