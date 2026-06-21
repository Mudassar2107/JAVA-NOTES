//we handle the generated exception (Arithmetic Exception)
//with a different type of exception class (ArrayIndexOutOfBoundsException).
public class Example8
{
	public static void main(String[] args)
	{
		try
		{
		   int data = 98/0;
		}
		
		catch(ArrayIndexOutOfBoundsException a)
		{
			System.out.println(a);
		}
		
		System.out.println("rest of the code..");
	}
}