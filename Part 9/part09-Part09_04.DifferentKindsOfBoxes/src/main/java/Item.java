
public class Item {

    private String name;
    private int weight;

    public Item(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public Item(String name) {
        this(name, 0);
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

	@Override
	public boolean equals(Object compared) {
		if (compared == null)
			return false;
		if (!(compared instanceof Item))
			return false;
		Item otherItem = (Item) compared;
		if (otherItem.name == null || this.name == null)
			return false;
		if (otherItem.name.equals(this.name))
			return true;
		return false;
	}

	public int hashCode() {
		if (this.name == null)
			return 0;
		return this.name.hashCode();
	}

}
