class Reentrant
{
	public synchronized void m()
	{
		n();
		System.out.println("this is m() method");
	}
	public synchronized void n()
	{
		System.out.println("this is n() method");
	}
}

public class Example
{
	public static void main(String[] args)
	{
		final Example e = new Example();
		
		Thread t1 = new Thread()
		{
		public void run()
		{
			e.m();
		}
		};
		t1.start();
	}
}