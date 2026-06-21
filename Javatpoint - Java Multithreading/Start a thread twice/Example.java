//Can we start a thread twice
public class Example extends Thread
{
	public void run()
	{
		System.out.println("thread is running..");
	}
	
	public static void main(String[] args)
	{
		Example t1 = new Example();
		t1.start();
		t1.start();
	}
}