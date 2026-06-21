import java.util.List;
import java.util.Arrays;

public class Sjoin1
{
	public static void main(String[] args)
	{
		// converting an array of string to the list
		List list<String> = Arrays.asList("Adnan", "Arkam", "Barkat", "Ajaz");
		String names = String.join(" | ", list);
		System.out.println(names);
	}
}