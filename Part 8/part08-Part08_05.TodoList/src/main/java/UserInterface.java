import java.util.Scanner;

public class UserInterface {

	private TodoList list;
	private Scanner scanner;

	public UserInterface(TodoList list, Scanner scanner) {
		this.list = list;
		this.scanner = scanner;
	}

	public void start() {
		while (true) {
			String command = scanner.nextLine();
			if (command.equals("stop"))
				break;
			else if (command.equals("add")) {
				System.out.println("To add: ");
				String internalCommand = scanner.nextLine();
				list.add(internalCommand);
			} else if (command.equals("list")) {
				list.print();
			} else if (command.equals("remove")) {
				System.out.println("Which one is removed? ");
				list.remove(Integer.valueOf(scanner.nextLine()));
			}
		}
	}

}
