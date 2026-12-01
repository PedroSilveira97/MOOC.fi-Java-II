import java.util.ArrayList;

public class Herd implements Movable {

	private ArrayList<Movable> herd;

	public Herd() {
		this.herd = new ArrayList<>();
	}

	public void addToHerd(Movable movable) {
		herd.add(movable);
	}

	public void move(int dx, int dy) {
		int index = 0;
		while (index < herd.size()) {
			herd.get(index).move(dx, dy);
			index++;
		}
	}

	public String toString() {
		int index = 0;
		String str = "";
		while (index < herd.size()) {
			str = str + herd.get(index).toString() + "\n";
			index++;
		}
		return str;
	}
}
