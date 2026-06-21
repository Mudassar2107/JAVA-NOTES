//Case 1: Handle Exception Using try-catch block
import java.io.IOException;
class M
{
	void method()throws IOException
	{
		throw new IOException("device error");
	}
}

public class Example2
{
	public static void main(String[] args)
	{
		try
		{
			M m = new M();
			m.method();
		}
		catch(Exception e)
		{
			System.out.println("Exception Handled");
		}
		
		System.out.println("Handle Exception Using try-catch block");
	}
}