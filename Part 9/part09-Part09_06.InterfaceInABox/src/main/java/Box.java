import java.util.ArrayList;

public class Box implements Packable {

	private ArrayList<Packable> list = new ArrayList<>();
	private double currentWeight;
	private double capacity;

	public Box(double capacity) {
		this.capacity = capacity;
	}

	@Override
	public double weight () {
		int index = 0;
		currentWeight = 0.0;
		while (index < list.size()) {
			currentWeight = currentWeight + list.get(index).weight();
			index++;
		}
		return currentWeight;
	}

	public void add(Packable item) {
		double currentWeight = this.weight();
		if (currentWeight + item.weight() <= capacity)
			list.add(item);
	}

	@Override
	public String toString() {
		return "Box: " + list.size() + " items, total weight " + this.weight() + " kg";
	}

}
