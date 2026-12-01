import java.util.ArrayList;

public class BoxWithMaxWeight extends Box {

	private int capacity;
	private ArrayList<Item> items;

	public BoxWithMaxWeight(int capacity) {
		this.capacity = capacity;
		this.items = new ArrayList<>();
	}

	@Override
	public void add(Item item) {
		int totalWeight = item.getWeight();
		for (Item itemInBox : this.items) {
			totalWeight += itemInBox.getWeight();
		}
		if (totalWeight <= this.capacity) {
			this.items.add(item);
		}
	}

	@Override
	public boolean isInBox(Item item) {
		return this.items.contains(item);
	}
}
