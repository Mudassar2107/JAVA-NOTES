import java.util.Arrays;
import java.util.List;

public class GC7
{
	public static void addNumber(List<? super Integer> list)
	{
		for (Object n:list)
		{
			System.out.println(n);
		}
	}
	
	public static void main(String[] args)
	{
		List<Integer> l1 = Arrays.asList(8,3,1);
		System.out.println("displaying the Integer values");
		addNumber(l1);
		
		List<Number> l2 = Arrays.asList(8.0,3.0,1.0);
		System.out.println("displaying the Number values");
		addNumber(l2);
	}
}