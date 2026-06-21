import java.io.*;
class M
{
	void method() throws IOException
	{
		throw new IOException("device error");
	}
}

public class T3
{
	public static void main(String[] args)
	{
		try
		{
			M m = new M();
			m.method();
		}
		catch(Exception x)
		{
			System.out.println("Exception handled");
		}
		System.out.println("Everything's good..Do you need any help");
	}
}