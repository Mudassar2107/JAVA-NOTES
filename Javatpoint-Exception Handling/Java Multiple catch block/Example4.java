//generate NullPointerException, but didn't provide the corresponding exception type
public class Example4
{
	public static void main(String[] args)
	{
		String s = null;
		try
		{
			System.out.println(s.length());
		}
		catch(ArithmeticException a)
		{
			System.out.println("Arithmetic Exceptionh");
		}
		catch(ArrayIndexOutOfBoundsException b)
		{
			System.out.println("ArrayIndexOutOfBounds Exception");
		}
		catch(Exception c)
		{
			System.out.println("Parent Exception");
		}
		System.out.println("generate NullPointerException, but didn't provide the corresponding exception type");
	}
}