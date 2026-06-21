//Iterating ArrayList using Iterator.
import java.util.*;
public class Example4
{
	public static void main(String[] args)
	{
		//ArrayList<String> list = new ArrayList<String>();
		ArrayList list = new ArrayList();
		list.add("Ammar");
		list.add("Zayan");
		list.add("Umaid");
		list.add("Hanifa");
		list.add("Zakira");
		list.add(20);
		list.add(32);
		Iterator itr = list.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
	}
}