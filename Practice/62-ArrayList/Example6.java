//Get and Set ArrayList
import java.util.*;
public class Example6
{
	public static void main(String[] args)
	{
		ArrayList<String> list = new ArrayList<String>();
		list.add("Apple");
		list.add("Mango");
		list.add("Grapes");
		list.add("Pineapple");
		System.out.println("Returning 1st element: "+list.get(1));
		list.set(1,"Dates");
		for(String fruits:list)
		{
			System.out.println(fruits);
		}
	}
}