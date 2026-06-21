//Difference between ArrayList and LinkedList
//Example of ArrayList and LinkedList in Java
import java.util.*;
public class Example16
{
	public static void main(String[] args)
	{
		ArrayList<String> list1 = new ArrayList<String>();
		
		list1.add("Mudassar");
		list1.add("Adnan");
		list1.add("Ayan");
		list1.add("Wahida");
		list1.add("Sayeed");
		
		LinkedList<String> list2 = new LinkedList<String>();
		list2.add("Sharif");
		list2.add("Hena");
		list2.add("Noman");
		list2.add("Toufiq");
		list2.add("Fahmida");
		
		System.out.println("ArrayList.. "+list1);
		System.out.println("LinkedList.. "+list2);
	}
}