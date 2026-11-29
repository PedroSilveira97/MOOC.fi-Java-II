public class BoxWithMaxWeight extends Box {

	private Item thisItem;

	public BoxWithMaxWeight (int capacity) {
		int totalWeight = 0;
		while (totalWeight <= capacity) {
			totalWeight = totalWeight + thisItem.getWeight;
			super.add(thisItem);
		}
	}

}
