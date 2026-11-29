import java.util.HashMap;

public class IOU {

	private HashMap <String, Double> debts;

	public IOU() {
		this.debts = new HashMap<>();
	}

	public void setSum(String toWhom, double amount) {
		if (!debts.containsKey(toWhom))
			debts.put(toWhom, amount);
		else {
			debts.replace(toWhom, debts.get(toWhom), debts.get(toWhom) + amount);
		}
	}

	public double howMuchDoIOweTo(String toWhom) {
		Object [] array = debts.keySet().toArray();
		int index = 0;
		while (index < array.length) {
			if (array[index].equals(toWhom))
				return debts.get(array[index]);
			index++;
		}
		return 0.0;
	}

}
