//to handle the exception without maintaining the order of exceptions
public class Example5
{
	public static void main(String[] args)
	{
		String s = null;
		try
		{
			System.out.println(s.length());
		}
		catch(Exception a)
		{
			System.out.println("task completed");
		}
		catch(ArrayIndexOutOfBoundsException b)
		{
			System.out.println("task1 completed");
		}
		catch(ArithmeticException c)
		{
			System.out.println("task2 completed");
		}
		System.out.println("to handle the exception without maintaining the order of exceptions");
	}
}