//Lecture
import java.util.*;
public class Example1
{
	public static void main(String[] args)
	{
		LinkedList ll = new LinkedList();
		ll.addFirst("Mr");
		ll.addLast("Sayeed");
		ll.add(1,"Mudassar");
		System.out.println(ll.getFirst());
		System.out.println(ll.get(1));
		System.out.println(ll.getLast());
	}
}