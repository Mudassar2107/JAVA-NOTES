//How to Sort ArrayList
import java.util.*;
public class Example7
{
	public static void main(String[] args)
	{
		System.out.println("Sorting FruitsName");
		
		List<String> list1 = new ArrayList<String>();
		list1.add("Grapes");
		list1.add("Apple");
		list1.add("Mango");
		list1.add("Dates");
		list1.add("Pineapple");
		list1.add("Waterlemon");
		
		Collections.sort(list1);
		
		for(String fruitsName:list1)
			System.out.println(fruitsName);
		
		System.out.println("Sorting Numbers");
		
		List<Integer> list2 = new ArrayList<Integer>();
		list2.add(52);
		list2.add(1);
		list2.add(3);
		list2.add(25);
		list2.add(10);
		list2.add(5);
		
		Collections.sort(list2);
		
		for(Integer Number:list2)
			System.out.println(Number);
	}
}