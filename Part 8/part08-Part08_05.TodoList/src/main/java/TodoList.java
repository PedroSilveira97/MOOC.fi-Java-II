import java.util.ArrayList;

public class TodoList {

	private ArrayList<String> list;

	public TodoList() {
		this.list = new ArrayList<>();
	}

	public void add(String task) {
		list.add(task);
	}

	public void print() {
		int index = 0;
		while (index < list.size()) {
			System.out.println(Integer.valueOf(index + 1) + ": " + list.get(index));
			index++;
		}
	}

	public void remove(int number) {
		if (number < list.size())
			list.remove(number - 1);
	}

	public ArrayList<String> getList() {
		return list;
	}

}
