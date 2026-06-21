//try block contains two exceptions.
//But at a time only one exception occurs and its corresponding catch block is executed.
public class Example3
{
	public static void main(String[] args)
	{
		int arr[] = new int[8];
		try
		{
			arr[8] = 54/0;
			System.out.println(arr[11]);
		}
		catch(ArrayIndexOutOfBoundsException a)
		{
			System.out.println("ArrayIndexOutOfBounds Exception");
		}
		catch(ArithmeticException b)
		{
			System.out.println("Arithmetic Exception");
		}
		catch(Exception c)
		{
			System.out.println("Parent Exception");
		}
		System.out.println("try block contains two exceptions");
	}
}