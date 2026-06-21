class X extends Thread
{
	public void run()
	{
		int a;
		for(a=1; a<6; a++)
		System.out.println("a="+a+"There");
	}
}
class Y extends Thread
{
	public void run()
	{
		int a;
		for(a=1; a<6; a++)
		System.out.println("a="+a+"Where");
	}
}
public class T6
{
	public static void main(String[] args)
	{
		X o1 = new X();
		Y o2 = new Y();
		o1.start();
		o2.start();
	}
}