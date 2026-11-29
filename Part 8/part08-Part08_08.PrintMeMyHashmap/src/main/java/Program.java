
import java.util.HashMap;

public class Program {


	public static void printKeys(HashMap<String, String> hashMap) {
		Object [] keys = hashMap.keySet().toArray();
		int index = 0;
		while (index < keys.length) {
			String key = (String) keys[index];
			System.out.println(key);
			index++;
		}
	}

	public static void printKeysWhere(HashMap<String, String> hashMap, String text) {
		Object [] keys = hashMap.keySet().toArray();
		int index = 0;
		while (index < keys.length) {
			String key = (String) keys[index];
			if (key.contains(text))
				System.out.println(key);
			index++;
		}
	}


	public static void printValuesOfKeysWhere(HashMap<String, String> hashMap, String text) {
		Object [] keys = hashMap.keySet().toArray();
		int index = 0;
		while (index < keys.length) {
			String key = (String) keys[index];
			String value = hashMap.get(key);
			if (key.contains(text))
				System.out.println(value);
			index++;
		}
	}

    public static void main(String[] args) {
        // Test your program here!
    }

}
