//Case 1: When an exception does not occur
public class Example1
{
	public static void main(String[] args)
	{
		try
		{
			int data = 98/2;
			System.out.println(data);
		}
		catch(NullPointerException e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("finally block is invoked");;
		}
		System.out.println("When an exception does not occur");
	}
}