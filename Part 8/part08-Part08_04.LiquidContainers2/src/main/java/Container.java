public class Container {

	private int currentVolume;
	private int maxVolume;

	public Container() {
		this.currentVolume = 0;
		this.maxVolume = 100;
	}

	public int contains() {
		return currentVolume;
	}

	public void add(int amount) {
		if (amount > 0) {
			if (currentVolume + amount >= 100)
				currentVolume = 100;
			else
				currentVolume = currentVolume + amount;
		}
	}

	public void remove(int amount) {
		if (amount > 0) {
			if (currentVolume - amount <= 0)
				currentVolume = 0;
			else
				currentVolume = currentVolume - amount;
		}
	}

	public String toString() {
		String str = currentVolume + "/100";
		return str;
	}

}
