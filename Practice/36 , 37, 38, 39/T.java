public class T extends Thread
{
	public static void main(String[] args)
	{
		T thread = new T();
		thread.start();
		System.out.println("this code is just come on my mind");
	}
	public void run()
	{
	System.out.println("this code is copy from my notebook");
    }
}