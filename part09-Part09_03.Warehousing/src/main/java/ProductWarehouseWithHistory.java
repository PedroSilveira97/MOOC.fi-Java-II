public class ProductWarehouseWithHistory extends ProductWarehouse {

	private ChangeHistory changeHistory;

	public ProductWarehouseWithHistory(String productName, double capacity, double initialBalance) {
		super(productName, capacity);
		changeHistory = new ChangeHistory();
		addToWarehouse(initialBalance);
	}

	public String history() {
		return this.changeHistory.toString();
	}

	@Override
	public void addToWarehouse(double amount) {
		super.addToWarehouse(amount);
		this.changeHistory.add(super.getBalance());
	}

	@Override
	public double takeFromWarehouse(double amount) {
		double taken = super.takeFromWarehouse(amount);
		this.changeHistory.add(super.getBalance());
		return taken;
	}

	public void printAnalysis() {
		System.out.print("Product: " + this.getName());
		System.out.print("History: " + this.history());
		System.out.print("Largest amount of product: " + this.changeHistory.maxValue());
		System.out.print("Smallest amount of product: " + this.changeHistory.minValue());
		System.out.print("Average: " + this.changeHistory.average());
	}

}
