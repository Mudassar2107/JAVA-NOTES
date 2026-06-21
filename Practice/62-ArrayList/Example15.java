//Difference between Array and ArrayList
//Example of ArrayList in Java
import java.util.*;
public class Example15
{
	public static void main(String[] args)
	{
		ArrayList<Float> list = new ArrayList<Float>();
		list.add(56.5f);
		list.add(9.12f);
		list.add(89.5f);
		list.add(54.6f);
		
		Iterator itr = list.iterator();
		while(itr.hasNext())
		{
			System.out.println("Example of ArrayList in Java.. "+itr.next());
		}
	}
}