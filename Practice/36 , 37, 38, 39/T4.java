public class T4 extends Thread
{
	public static int amount = 10;
	
	public static void main(String[] args)
	{
		T4 x = new T4();
		x.start();
		// wait for the thread to finish
		while(x.isAlive())
		{
			System.out.println("Waiting....");
		}
		// update amount and print its value
		System.out.println("T4: "+ amount);
		amount++;
		System.out.println("T4: "+ amount);
	}
	public void run()
	{
		amount++;
	}
}