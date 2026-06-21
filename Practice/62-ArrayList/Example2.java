//Javatpoint
import java.util.*;
public class Example2
{
	public static void main(String[] args)
	{
		ArrayList l1 = new ArrayList();
		ArrayList l2 = new ArrayList();
		l1.add("Mudassar");
		l1.add("Sayeed");
		l1.add("Wahida");
		l1.add("Soni");
		l2.add("Babar");
		l2.add("Akbar");
		l1.add("Mudassar");
		l2.add("Faiyaz");
		l1.addAll(l2);
		l1.add(3,"Begum");
		l1.set(3,"Sayeed");
		//X l1.subList(1,4);
		//l1.remove(6);
		//X l1.indexOf("Babar");
		//X l1.get(5);
		//l1.retainAll(l2);
		//l1.clear();
		//X l1.isEmpty();
		Iterator it = l1.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		System.out.println(l1.size());
		System.out.println(l1.subList(0,4));
		//System.out.println(l1.lastIndexOf("Mudassar"));
		//System.out.println(l1.indexOf("Babar"));
		//System.out.println(l1.get(5));
		//System.out.println(l1.isEmpty());
	}
}