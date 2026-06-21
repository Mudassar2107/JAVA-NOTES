class A implements Runnable
{
	public void run()
	{
		int x;
		for(x=0; x<5; x++)
		System.out.println("Mudassar "+x);
	}
}
class B implements Runnable
{
	public void run()

	{
		int x;
		for(x=0; x<5; x++)
		System.out.println("Adnan "+x);
	}
}
public class T5
{
	public static void main(String[] args)
	{
		Thread t1 = new Thread(new A());
		Thread t2 = new Thread(new B());
		t1.start();
		t2.start();
	}
}