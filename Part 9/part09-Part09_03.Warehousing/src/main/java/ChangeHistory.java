import java.util.ArrayList;

public class ChangeHistory {

	private ArrayList<Double> list;

	public ChangeHistory() {
		this.list = new ArrayList<>();
	}

	public void add(double status) {
		this.list.add(status);
	}

	public void clear() {
		this.list.clear();
	}

	public String toString() {
		return this.list.toString();
	}

	public double maxValue() {
		if (list.isEmpty())
			return 0.0;
		double maxValue = list.get(0);
		int index = 0;
		while (index < list.size()) {
			if (list.get(index) > maxValue)
				maxValue = list.get(index);
			index++;
		}
		return maxValue;
	}

	public double minValue() {
		if (list.isEmpty())
			return 0.0;
		double minValue = list.get(0);
		int index = 0;
		while (index < list.size()) {
			if (list.get(index) < minValue)
				minValue = list.get(index);
			index++;
		}
		return minValue;
	}

	public double average() {
		if (this.list.isEmpty())
			return 0.0;
		double sum = 0;
		int index = 0;
		double avg;
		while (index < list.size()) {
			sum = sum + list.get(index);
			index++;
		}
		avg = sum / (index);
		return avg;
	}

}
 