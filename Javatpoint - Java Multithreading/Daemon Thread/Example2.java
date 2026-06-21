public class Example2 extends Thread
{
	public void run()
	{
		System.out.println("Name: "+Thread.currentThread().getName());
		
		System.out.println("Daemon: "+Thread.currentThread().isDaemon());
	}
	
	public static void main(String[] args)
	{
		Example2 e1 = new Example2();
		Example2 e2 = new Example2();
		
		e1.start();
		e1.setDaemon(true);
		e2.start();
	}
} 