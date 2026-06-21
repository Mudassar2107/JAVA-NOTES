//Example of currentThread() method
public class Example2 extends Thread
{
	public void run()
	{
		System.out.println(Thread.currentThread().getName());
	}
	
	public static void main(String[] args)
	{
		Example2 e1 = new Example2();
		e1.start();
	}
}