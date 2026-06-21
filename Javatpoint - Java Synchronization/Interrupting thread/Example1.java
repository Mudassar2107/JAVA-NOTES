//Example of interrupting a thread that stops working
class Example1 extends Thread
{
	public void run()
	{
		try
		{
			Thread.sleep(1000);
			System.out.println("Task");
		}
		catch(InterruptedException e)
		{
			throw new RuntimeException("Thread interrupted.."+e);
		}
	}
	
	public static void main(String[] args)
	{
		Example1 t1 = new Example1();
		t1.start();
		try
		{
			t1.interrupt();
		}
		catch(Exception e)
		{
			System.out.println("Exception Handled"+e);
		}
	}
}