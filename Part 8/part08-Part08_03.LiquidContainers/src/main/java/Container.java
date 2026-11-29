public class Container {

	private int maxVolume;
	private int currentVolume;

	public Container() {
		this.maxVolume = 100;
		this.currentVolume = 0;
	}

	public void add(int amount) {
		if (amount > 0) {
			if (currentVolume + amount < maxVolume)
				currentVolume = currentVolume + amount;
			else
				currentVolume = 100;
		}
	}

	public void remove(int amount) {
		if (amount > 0) {
			if (currentVolume - amount < 0)
				currentVolume = 0;
			else
				currentVolume = currentVolume - amount;
		}
	}

	public int getVolume() {
		return currentVolume;
	}
}
