import java.util.ArrayList;
import java.util.HashMap;

public class StorageFacility {

	private HashMap<String, ArrayList<String>> storageUnit;

	public StorageFacility() {
		this.storageUnit = new HashMap<>();
	}

	public void add(String unit, String item) {
		if (!storageUnit.containsKey(unit))
			storageUnit.put(unit, new ArrayList<>());
		this.storageUnit.get(unit).add(item);
	}

	public ArrayList<String> contents(String storageUnit) {
		if (!this.storageUnit.containsKey(storageUnit))
			return new ArrayList<>();
		return this.storageUnit.get(storageUnit);
	}

	public void remove(String storageUnit, String item) {
		if (!this.storageUnit.containsKey(storageUnit))
			return;
		this.storageUnit.get(storageUnit).remove(item);
		if (this.storageUnit.get(storageUnit).isEmpty())
			this.storageUnit.remove(storageUnit);
	}

	public ArrayList<String> storageUnits() {
		return new ArrayList<>(this.storageUnit.keySet());
	}
}
