//Let's see an example to handle another unchecked exception.
public class Example9
{
	public static void main(String[] args)
	{
		try
		{
		  int a[] = {5,6,8,3,9};
		  System.out.println(a[10]);
		}
		
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
		System.out.println("example to handle another unchecked exception");
	}
}