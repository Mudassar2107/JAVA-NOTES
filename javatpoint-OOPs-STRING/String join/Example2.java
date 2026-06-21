//Java String join() Method Example 2
public class Example2
{
	public static void main(String[] args)
	{
		String date = String.join("/","26","08","2020");
		System.out.println("Today's date: "+date);
		String time = String.join(":","01","30","28");
		System.out.println("Time is: "+time);
	}
}