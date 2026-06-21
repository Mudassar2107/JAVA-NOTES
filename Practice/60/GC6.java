import java.util.Arrays;
import java.util.List;

public class GC6
{
	public static void display(List<?> list)
	{
		for(Object o:list)
		{
			System.out.println(o);
		}
	}
	
	public static void main(String[] args)
	{
		List<Integer> l1 = Arrays.asList(5,8,6);
		System.out.println("displaying the Integer values");
		display(l1);
		List<String> l2 = Arrays.asList("five","eight","nine");
		System.out.println("displaying the String values");
		display(l2);
	}
}