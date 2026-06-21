//By default, Checked Exceptions are not forwarded in calling chain (propagated).
public class Example2
{
	void x()
	{
		throw new java.io.IOException ("System Error");
	}
	void y()
	{
		x();
	}
	void z()
	{
		try
		{
			y();
		}
		catch(Exception e)
		{
			System.out.println("Exception Handled");
		}
	}
	
	public static void main(String[] args)
	{
		Example2 obj = new Example2();
		obj.z();
		System.out.println("Checked Exceptions");
	}
}