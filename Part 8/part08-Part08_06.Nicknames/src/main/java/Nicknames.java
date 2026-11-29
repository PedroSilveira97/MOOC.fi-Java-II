
import java.util.HashMap;

public class Nicknames {

    public static void main(String[] args) {
		HashMap<String, String> object = new HashMap<>();
		object.put("matthew","matt");
		object.put("michaed", "mix");
		object.put("arthur", "artie");

		String nickname = object.get("matthew");
    }

}
