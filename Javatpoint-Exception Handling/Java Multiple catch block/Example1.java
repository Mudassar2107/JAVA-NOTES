//Let's see a simple example of java multi-catch block.
public class Example1
{
	public static void main(String[] args)
	{
		int arr[] = new int[6];
		
		try
		{
			arr[5] = 52/0;
		}
		catch(ArithmeticException a)
		{
			System.out.println("Arithmetic Exception occur");
		}
		catch(ArrayIndexOutOfBoundsException b)
		{
			System.out.println("ArrayIndexOutOfBounds Exception occur");
		}
		catch(Exception c)
		{
			System.out.println("Parent Exception occur");
		}
		System.out.println("example of java multi-catch block.");
	}
}