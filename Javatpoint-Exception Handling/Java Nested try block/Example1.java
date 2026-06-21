public class Example1
{
	public static void main(String[] args)
	{
		try
		{
			//inner try block 1
			try
			{
				System.out.println("going to divide by zero");
				int x = 62/0;
			}
			catch(ArithmeticException a)
			{
				System.out.println(a);
			}
			//inner try block 2
			try
			{
				int arr[] = new int[6];
				
				arr[6] = 5;
			}
			catch(ArrayIndexOutOfBoundsException b)
			{
				System.out.println(b);
			}
			
			System.out.println("other statement");
		}
		catch(Exception d)
		{
			System.out.println("handled the exception (outer catch)");
		}
		
		System.out.println("normal flow");
	}
}