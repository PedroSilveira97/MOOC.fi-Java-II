
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
		Container first = new Container();
		Container second = new Container();

        while (true) {
            System.out.print("> ");

			System.out.println("First: " + first.getVolume() + "/100");
			System.out.println("Second: " + second.getVolume() + "/100");
            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
			} else {
				String[] array = input.split(" ");
				String command = array[0];
				String amount = array[1];
				if (command.equals("add"))
					first.add(Integer.valueOf(amount));
				else if (command.equals("remove"))
					second.remove(Integer.valueOf(amount));
				else if (command.equals("move")) {
					if (first.getVolume() - Integer.valueOf(amount) > 0) {
						first.remove(Integer.valueOf(amount));
						second.add(Integer.valueOf(amount));
					} else {
						second.add(first.getVolume());
						first.remove(Integer.valueOf(amount));
					}
				}
			}
        }
    }

}
