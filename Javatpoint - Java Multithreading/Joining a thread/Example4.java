//The currentThread() method:
public class Example4 extends Thread
{
	public void run()
	{
		System.out.println(Thread.currentThread().getName());
	}
	
	public static void main(String[] args)
	{
		Example4 e1 = new Example4();
		Example4 e2 = new Example4();
		
		e1.start();
		e2.start();
	}
}