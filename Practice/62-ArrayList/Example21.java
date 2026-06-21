//When to use ArrayList and LinkedList in Java
//LinkedListList Example
import java.util.*;
public class Example21
{
	public static void main(String[] args)
	{
		LinkedList<Integer> ll = new LinkedList<Integer>();
		
		ll.add(98);
		ll.add(890);
		ll.add(021);
		ll.add(98);
		ll.add(74);
		
		for(Integer list:ll)
		{
			System.out.println(list);
		}
	}
}