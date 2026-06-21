//Java String compareTo(): NullPointerException

public class Example5
{
	public static void main(String[] args)
	{
		String s = null;
		
		// null is invoking the compareTo method. Here the NullPointerException will be raised
		int no = s.compareTo("India is my country");
		
		System.out.println(no);
	}
}