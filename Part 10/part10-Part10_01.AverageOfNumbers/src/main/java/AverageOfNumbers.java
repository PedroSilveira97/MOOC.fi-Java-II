import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Write your program here
		System.out.println("Input numbers, type \"end\" to stop.");
		Integer sum = 0;
		Integer count = 0;
		double avg;
		while (true) {
			String nextLine = scanner.nextLine();
			if (nextLine.equals("end")) {
				break;
			}
			sum = sum + Integer.valueOf(nextLine);
			count++;
		}
		avg = (sum * 1.0) / count;
		System.out.println("average of numbers: " + avg);
    }
}
