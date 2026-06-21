//Iterating ArrayList using For-each loop
import java.util.*;
public class Example5
{
	public static void main(String[] args)
	{
		ArrayList<String> list = new ArrayList<String>();
		list.add("Taj");
		list.add("Arsalan");
		list.add("Shiraz");
		list.add("Park Hotel");
		for(String Hotel:list)
		{
			System.out.println(Hotel);
		}
	}
}