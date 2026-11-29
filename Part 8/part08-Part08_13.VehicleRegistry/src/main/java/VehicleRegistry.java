import java.util.ArrayList;
import java.util.HashMap;

public class VehicleRegistry {

	private HashMap <LicensePlate ,String> registry = new HashMap<>();

	public boolean add(LicensePlate licensePlate, String owner) {
		if (registry.get(licensePlate) == null) {
			registry.put(licensePlate, owner);
			return true;
		}
		return false;
	}

	public String get(LicensePlate licensePlate) {
		return registry.get(licensePlate);
	}

	public boolean remove(LicensePlate licensePlate) {
		if (registry.containsKey(licensePlate)) {
			registry.remove(licensePlate);
			return true;
		}
		return false;
	}

	public void printLicensePlates() {
		Object [] array = registry.keySet().toArray();
		int index = 0;
		while (index < array.length) {
			System.out.println(array[index]);
			index++;
		}
	}

	public void printOwners() {
		Object [] array = registry.values().toArray();
		ArrayList <String> printedOwners = new ArrayList<>();
		int index = 0;
		while (index < array.length) {
			String owner = (String) array[index];
			if (!printedOwners.contains(owner)) {
				System.out.println(owner);
				printedOwners.add(owner);
			}
			index++;
		}
	}

}
