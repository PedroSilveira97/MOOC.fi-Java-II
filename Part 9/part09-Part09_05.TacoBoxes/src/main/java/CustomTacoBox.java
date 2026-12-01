public class CustomTacoBox implements TacoBox {

	private int tacos;

	public CustomTacoBox(int customTacos) {
		if (customTacos > 0)
			tacos = customTacos;
		else
			tacos = 0;
	}

	@Override
	public int tacosRemaining() {
		return this.tacos;
	}

	@Override
	public void eat() {
		if (tacos > 0)
			tacos--;
	}

}
