public class T2 implements Runnable
{
	public static void main(String[] args)
	{
		T2 o = new T2();
		Thread thread = new Thread(o);
		thread.start();
		System.out.println("The way to get started is to quit talking and begin doing");
	}
	public void run()
	{
		System.out.println("Life is what happens when you're busy making other plans");
	}
}