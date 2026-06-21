//checked exceptions can be propagated by throws keyword
import java.io.IOException;
public class Example1
{
	void m()throws IOException
	{
		throw new IOException("System Default");
	}
	void n()throws IOException
	{
		m();
	}
	void p()
	{
		try
		{
			n();
		}
		catch(Exception e)
		{
			System.out.println("Exception Handled");
		}
	}
	
	public static void main(String[] agrs)
	{
		Example1 obj = new Example1();
		obj.p();
		System.out.println("checked exceptions can be propagated by throws keyword");
	}
}