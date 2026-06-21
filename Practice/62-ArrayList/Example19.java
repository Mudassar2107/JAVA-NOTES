//Difference between Array and ArrayList
//Example of ArrayList
import java.util.*;
public class Example19
{
	public static void main(String[] args)
	{
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(65);
		list.add(78);
		list.add(1025);
		list.add(210);
		
		for(Integer List:list)
		{
			System.out.print(List+" ");
		}
	}
}