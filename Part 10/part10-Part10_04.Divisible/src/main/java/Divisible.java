
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Divisible {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(3);
        numbers.add(2);
        numbers.add(-17);
        numbers.add(-5);
        numbers.add(7);

        ArrayList<Integer> divisible = divisible(numbers);

        divisible.stream()
                .forEach(luku -> System.out.println(luku));
    }

    public static ArrayList<Integer> divisible(ArrayList<Integer> numbers) {
		int index = 0;
		ArrayList<Integer> list = new ArrayList<>();
		while (index < numbers.size()) {
			if (numbers.get(index) % 2 == 0 || numbers.get(index) % 3 == 0 || numbers.get(index) % 5 == 0)
				list.add(numbers.get(index));
			index++;
		}
        return list;
    }

}
