import java.util.ArrayList;


public class Main {

	private ArrayList<Person> persons = new ArrayList();

    public static void main(String[] args) {
        // write your test code here
    }

	public static void printPersons(ArrayList<Person> persons) {
		int index = 0;
		while (index < persons.size()) {
			System.out.println(persons.get(index));
			index++;
			
		}
	}

}
