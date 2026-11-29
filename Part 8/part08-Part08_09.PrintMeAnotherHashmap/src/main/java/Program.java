
import java.util.HashMap;

public class Program {

	public static void printValues(HashMap<String, Book> hashMap) {
		Object [] array = hashMap.keySet().toArray();
		int index = 0;
		while (index < array.length) {
			System.out.println(hashMap.get(array[index]));
			index++;
		}
	}

	public static void printValueIfNameContains(HashMap<String, Book> hashMap, String text) {
		Object [] array = hashMap.keySet().toArray();
		int index = 0;
		while (index < array.length) {
			Book book = hashMap.get(array[index]);
			if (book.getName().contains(text))
				System.out.println(book);
			index++;
		}
	}

    public static void main(String[] args) {
        // Test your program here!
    }

}
