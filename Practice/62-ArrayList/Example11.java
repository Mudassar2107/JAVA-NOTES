//Java ArrayList example to add elements
//Java ArrayList example to remove elements
//Java ArrayList example of retainAll() method
//Java ArrayList example of isEmpty() method
import java.util.*;
public class Example11
{
	public static void main(String[] args)
	{
		//Adding
		ArrayList list1 = new ArrayList();
		list1.add("Rizwan");
		list1.add("Shoaib");
		list1.add("Arman");
		list1.add("Arham");
		list1.add(1,"Khan");
		
		ArrayList list2 = new ArrayList();
		list2.add("Salman");
		list2.add("Feroz");
		list1.addAll(list2);
		
		ArrayList list3 = new ArrayList();
		list3.add(20);
		list3.add(25);
		list3.add(65);
		list3.add(19);
		list3.add(33);
		list3.add(35);
		list1.addAll(list3);
		
		//Removing
		list1.remove("Khan");
		//list1.remove(0);
		//list1.removeAll(list2);
		list1.removeAll(list3);
		
		//list1.clear();
		
		//Retain function
		//list1.retainAll(list2);
		
		
		Iterator itr = list1.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println("ArrayList Size: "+list1.size());
		System.out.println("Is ArrayList Empty: "+list1.isEmpty());
	}
}