// java code for thread creation by extending
// the thread class
class MultithreadDemo extends Thread
{
	public void run()
	{
		try
		{
			// displaying the thread that is running
			System.out.println("Thread " + Thread.currentThread().getId()
			+ " is running");
		}
		catch (Exception x)
		{
			// throwimg an Exception
			System.out.println("Exception is caught");
		}
	}
}
public class M
{
	public static void main(String[] args)
	{
		int n = 10; // no. of threads
		for(int i = 0; i < n; i++)
		{
			MultithreadDemo obj
			= new MultithreadDemo();
			obj.start();
		}
	}
}