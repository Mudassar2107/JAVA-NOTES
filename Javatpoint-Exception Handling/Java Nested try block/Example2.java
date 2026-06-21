public class Example2
{
	public static void main(String[] args)
	{
		try
		{
			//inner try block1
			try
			{
				//inner try block2
				try
				{
					int a[] = {5,8,6,3,54};
					
					System.out.println(a[10]);
				}
				catch(ArithmeticException a)
				{
					System.out.println("Arithmetic Exception");
					System.out.println("inner try block2");
				}
			}
			catch(ArithmeticException b)
				{
					System.out.println("Arithmetic Exception");
					System.out.println("inner try block1");
				}
		}
		catch(ArrayIndexOutOfBoundsException c)
		{
			System.out.println(c);
			System.out.println("outer(main) try block");
		}
		catch(Exception d)
		{
			System.out.println("Exception");
			System.out.println("handled in main try-block");
		}
	}
}