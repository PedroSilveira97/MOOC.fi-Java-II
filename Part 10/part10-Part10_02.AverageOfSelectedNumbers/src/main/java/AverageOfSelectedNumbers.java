import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		ArrayList<Integer> list = new ArrayList<>();
        // toteuta ohjelmasi tänne
		while (true) {
			String next = scanner.nextLine();
			if (next.equals("end"))
				break;
			Integer number = Integer.valueOf(next);
			list.add(number);
		}

		System.out.println("print the average number of the negative numbers or the positive numbers? (n/p)");
		String filter;
		while (true) {
			String scan = scanner.nextLine();
			if ( scan.equals("p") || scan.equals("n")) {
				filter = scan;
				break;
			}
		}

		int sum = 0;
		int index = 0;
		int count = 0;
		double avg;

		if (filter.equals("n")) {
			while (index < list.size()) {
				if (list.get(index) < 0) {
					sum = sum + list.get(index);
					count++;
				}
				index++;
			}
			avg = 1.0 * sum / count;
			System.out.println("Average of negative numbers: " + avg);
		}

		else {
			while (index < list.size()) {
				if (list.get(index) >= 0) {
					sum = sum + list.get(index);
					count++;
				}
				index++;
			}
			avg = 1.0 * sum / count;
			System.out.println("Average of positive numbers: " + avg);
		}
    }
}
