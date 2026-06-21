//Find the sum of all ArrayList
import java.util.*;
public class Example10
{
	public static void main(String[] args)
	{
		ArrayList<Integer> list = new ArrayList<Integer>();
		//list.add(45);
		//list.add(10);
		//list.add(65);
		//list.add(30);
		//System.out.println(list.isEmpty());
		int result = sumOfNum(list);
		System.out.println(result);
	}
	static int sumOfNum(ArrayList<Integer> list)
	{
		int sum = 0;
		for(int i=0; i<list.size(); i++)
		{
			sum = sum + list.get(i);
		}
		return sum;
	}
	
	boolean val = checkList(list);
	{
		
	}
}