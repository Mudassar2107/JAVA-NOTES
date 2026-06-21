//When to use ArrayList and LinkedList in Java
//ArrayList Example
import java.util.*;
public class Example20
{
	public static void main(String[] args)
	{
		ArrayList<String> list = new ArrayList<String>();
		
		list.add("Mudassar");
		list.add("Ahmed");
		list.add("Azlan");
		list.add("Aman");
		list.add("Intehkab");
		
		for(String Al:list)
		{
			System.out.println(Al);
		}
	}
}