//Java String equals() Method Example 3
import java.util.ArrayList;
public class Example3
{
	public static void main(String[] args)
	{
		String s = "Mudassar";
		ArrayList<String> list = new ArrayList<>();
		list.add("Adnan");
		list.add("Ammar");
		list.add("Zayan");
		list.add("Rehan");
		list.add("Ayan");
		for(String s1: list)
		{
			if(s1.equals(s))
			{
				System.out.println("Sayeed is present");
			}
			else System.out.println("Sayeed is absent");
		}
	}
}