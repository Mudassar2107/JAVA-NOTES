//How to Sort ArrayList in Java
//Sort ArrayList in Ascending Order
//Sort ArrayList in Descending Order
import java.util.*;
public class Example12
{
	public static void main(String[] args)
	{
		ArrayList list = new ArrayList();
		list.add("Creta");
		list.add("Kia");
		list.add("BMW");
		list.add("Ferrai");
		list.add("Audi");
		list.add("Mercedes");
		list.add("Jaguar");
		list.add("Scorpio");
		
		System.out.println("Before sorting.. "+list);
		
		Collections.sort(list, Collections.reverseOrder());
		
		System.out.println("After sorting.. "+list);
	}
}
//Ascending order -> Collections.sort();
//Descending order -> Collections.sort(list, Collections.reverseOrder());