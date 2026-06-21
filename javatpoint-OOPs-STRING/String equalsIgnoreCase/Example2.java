//Java String equalsIgnoreCase() Method Example 2
import java.util.ArrayList;
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "Mudassar Sayeed";
		ArrayList<String> list = new ArrayList<>();
		list.add("Ayan");
		list.add("Faizan");
		list.add("Razi");
		list.add("MuDassaR saYeeD");
		for(String s2 : list)
		{
			if(s2.equalsIgnoreCase(s1))
			{
				System.out.println("Mudassar Sayeed is present");
			}
		}
	}
}