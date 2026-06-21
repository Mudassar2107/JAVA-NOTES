//Difference between ArrayList and Vector
//Example of Java ArrayList
import java.util.*;
public class Example22
{
	public static void main(String[] args)
	{
		ArrayList list = new ArrayList();
		
		list.add("Taj Mahal");
		list.add("Red Fort");
		list.add("Eiffel Tower");
		list.add("New Zealand");
		
		Iterator it = list.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
	}
}