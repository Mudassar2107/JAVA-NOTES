public class C
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println(5/0);
			System.out.println("In try");
		}
		catch (ArithmeticException x)
		{
			System.out.println("exception: "+x.getMessage());
		}
		System.out.println("Heya");
		
	}
}