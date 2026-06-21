import java.util.*;
public class Example1
{
	public static void main(String[] args)
	{
		ArrayList list = new ArrayList(6);
		list.add("Ajaz");
		list.add("Adnan");
		list.add("Rehan");
		list.add("Zayan");
		list.add(3,"Noman");
		//list.size();
		Iterator it = list.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		//System.out.println(list.size);
	}
}