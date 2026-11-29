public class MisplacingBox extends Box {

	private Item thisItem;

	public MisplacingBox() {
		super();
	}

	@Override @Override
	public boolean isInBox(Item item) {
		return false;
	}

}
