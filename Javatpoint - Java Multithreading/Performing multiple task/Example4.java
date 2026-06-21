//Same example as above by annonymous class that extends Thread class:
////Program of performing two tasks by two threads
public class Example4
{
	public static void main(String[] args)
	{
		Thread t1 = new Thread()
		{
			public void run()
			{
				System.out.println("performing task one");
			}
		};
		
		Thread t2 = new Thread()
		{
			public void run()
			{
				System.out.println("performing task two");
			}
		};
		
		t1.start();
		t2.start();
	}
}