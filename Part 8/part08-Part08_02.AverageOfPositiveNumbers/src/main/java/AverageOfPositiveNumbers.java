
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		int sum = 0;
		double avg;
		int count = 0;
		while (true) {
			Integer input = Integer.valueOf(scanner.nextLine());
			if (input == 0) {
				break;
			} else if (input > 0) {
				sum = sum + input;
				count++;
			}
		}
		avg = (1.0) * sum / count;
		if (count == 0) {
			System.out.println("Cannot calculate the average");
		} else {
			System.out.println(avg);
		}
    }
}
