//Simple example of Daemon thread in java
public class Example1 extends Thread
{
	public void run()
	{
		if(Thread.currentThread().isDaemon())
		{
			System.out.println("Daemon Thread work");
		}
		else
		{
			System.out.println("User Thread work");
		}
	}
	
	public static void main(String[] args)
	{
		Example1 e1 = new Example1();
		Example1 e2 = new Example1();
		Example1 e3 = new Example1();
		
		e1.setDaemon(true);
		
		e1.start();
		e2.start();
		e3.start();
	}
}