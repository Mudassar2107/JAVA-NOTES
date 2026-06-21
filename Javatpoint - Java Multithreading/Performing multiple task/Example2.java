//Program of performing single task by multiple threads
public class Example2 extends Thread
{
	public void run()
	{
		System.out.println("performing task one");
	}
	
	public static void main(String[] args)
	{
		Thread t1 = new Thread(new Example2());
		
		Thread t2 = new Thread(new Example2());
		
		t1.start();
		t2.start();
	}
}