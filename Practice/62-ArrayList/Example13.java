//How to Sort ArrayList in Java
//Let's see another example that sorts an ArrayList of Integer type(Ascending Order).
//Sort ArrayList in Descending Order
import java.util.*;
public class Example13
{
	public static void main(String[] args)
	{
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(20);
		list.add(89);
		list.add(70);
		list.add(21);
		list.add(65);
		list.add(105);
		list.add(131);
		list.add(320);
		
		System.out.println("Before sorting.. ");
		for(int num:list)
		{	
			System.out.println(num);
		}	
		
		Collections.sort(list, Collections.reverseOrder());
		
		System.out.println("After sorting.. ");
		for(int num:list)
		{	
			System.out.println(num);
		}	
	}
}
//Ascending order -> Collections.sort();
//Descending order -> Collections.sort(list, Collections.reverseOrder());