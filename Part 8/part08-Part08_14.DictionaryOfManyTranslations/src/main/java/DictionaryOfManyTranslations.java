import java.util.ArrayList;
import java.util.HashMap;

public class DictionaryOfManyTranslations {

	private HashMap <String, ArrayList<String>> dictionary;

	public DictionaryOfManyTranslations() {
		dictionary = new HashMap();
	}

	public void add(String word, String translation) {
		if (!dictionary.containsKey(word))
			dictionary.put(word, new ArrayList<>());
		this.dictionary.get(word).add(translation);
	}

	public ArrayList<String> translate(String word) {
		if (this.dictionary.containsKey(word))
			return dictionary.get(word);
		return new ArrayList<>();
	}

	public void remove(String word) {

		if (dictionary.containsKey(word))
			dictionary.remove(word);

	}

}
