
import java.util.ArrayList;
import java.util.Scanner;
import java.util.function.Consumer;

public class LimitedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		ArrayList<Integer> list = new ArrayList<>();
		while (true) {
			Integer n = Integer.valueOf(scanner.nextLine());
			if (n < 0)
				break;
			else if (1 <= n && n <= 5)
				list.add(n);
		}
		list.stream()
			.filter(n -> n >= 1 && n <= 5)
			.forEach(System.out::println);
	}
}
