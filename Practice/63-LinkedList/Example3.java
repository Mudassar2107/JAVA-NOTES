//Java LinkedList Example to reverse a list of elements
import java.util.*;
public class Example3
{
	public static void main(String[] args)
	{
		LinkedList list = new LinkedList();
		list.add("Wahab");
		list.add("Mushtaq");
		list.add("Arman");
		list.add("Wahid");
		list.add("Ghulam");
		list.add("Mehtab");
		
		Iterator itr = list.descendingIterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
	}
}