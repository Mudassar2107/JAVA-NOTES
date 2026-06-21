//2) Java Thread Example by implementing Runnable interface
class Example2 implements Runnable
{
	public void run()
	{
		System.out.println("Thread is running..");
	}
	
	public static void main(String[] args)
	{
		Example2 e1 = new Example2();
		Thread t1 = new Thread(e1);
		t1.start();
	}
}