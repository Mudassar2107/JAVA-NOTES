//Example of interrupting a thread that doesn't stop working
class Example2 extends Thread
{
	public void run()
	{
		try
		{
			Thread.sleep(1000);
			System.out.println("Task");
		}
		catch(Exception e)
		{
			System.out.println("Exception Handled"+e);
		}
		System.out.println("Thread is running..");
	}
	
	public static void main(String[] args)
	{
		Example2 t1 = new Example2();
		t1.start();
		
		t1.interrupt();
	}
}