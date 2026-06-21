//Java LinkedList Example
//Java LinkedList example to add elements
//Java LinkedList example to remove elements
import java.util.*;
public class Example2
{
	public static void main(String[] args)
	{
		//Adding method
		LinkedList list1 = new LinkedList();
		list1.add("Ayan");
		list1.add("Arman");
		list1.add("Adnan");
		list1.add("Aquib");
		list1.add("Arbaz");
		
		LinkedList list2 = new LinkedList();
		list2.add("Sayeed");
		list2.add("Ahmed");
		list2.add("Khan");
		list2.add("Hussain");
		list2.add("Alam");
		list1.addAll(list2);
		
		LinkedList list3 = new LinkedList();
		list3.add(25);
		list3.add(14);
		list3.add(32);
		list3.add(44);
		list3.add(27);
		list1.addAll(list3);
		
		//Removing method
		list1.remove("Ayan");
		list1.remove("Sayeed");
		list1.remove(0);
		list1.remove("Ahmed");
		list1.removeAll(list3);
		list1.removeFirst();
		list1.removeLast();
		list1.removeFirstOccurrence("Aquib");
		list1.removeLastOccurrence("Hussain");
		
		list1.clear();
		
		Iterator itr = list1.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println("LinkedList size: "+list1.size());
	}
}