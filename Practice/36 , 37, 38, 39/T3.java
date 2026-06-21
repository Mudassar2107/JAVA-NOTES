public class T3 extends Thread
{
	public static int amount = 0;
	
	public static void main(String[] args)
	{
		T3 thread = new T3();
		thread.start();
		System.out.println(amount);
		amount++;
		System.out.println(amount);
	}
	public void run()
	{
		amount++;
	}
}