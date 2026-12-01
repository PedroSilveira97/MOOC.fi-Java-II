import main.java.ChangeHistory;

public class ProductWarehouseWithHistory extends ChangeHistory {

	private String productName;
	private Double capacity;
	private Double initialBalance;

	public ProductWarehouseWithHistory (String productName, Double capacity, Double initialBalance) {
		this.productName = productName;
		this.capacity = capacity;
		this.initialBalance = initialBalance;
	}

	public String history() {
		Super name = this.productName;
		Super capacity = this.capacity;
		Super balance = this.initialBalance;
		return Super.toString();
	}

	public void addToWarehouse(Double amount) {
		Super list;
		list.addToWarehouse(amount);
		list.history();
	}

	public void takeFromWarehouse(Double amount) {
		Super list;
		list.takeFromWarehouse(amount);
		list.history();
	}

	public void printAnalysis() {
		Super list;
		System.out.print(list.history());
	}

}
