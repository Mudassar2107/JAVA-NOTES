import java.io.IOException;
class T2
{
	void m() throws IOException
	{
		throw new IOException("device error"); // checked exception
	}
	void n() throws IOException
	{
		m();
	}
	void p()
	{
		try
		{
			n();
		}
		catch(Exception x)
		{
			System.out.println("Exception handled");
		}
	}
	public static void main(String[] args)
	{
		T2 t = new T2();
		t.p();
		System.out.println("everything's fine");
	}
}