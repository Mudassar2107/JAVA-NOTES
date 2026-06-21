//Example of naming a thread
public class Example1 extends Thread
{
	public void run()
	{
		System.out.println("running..");
	}
	
	public static void main(String[] args)
	{
		Example1 e1 = new Example1();
		Example1 e2 = new Example1();
		
		System.out.println("Name of e1: "+e1.getName());
		System.out.println("Name of e2: "+e2.getName());
		
		e1.start();
		e2.start();
		
		e1.setName("Mudassar");
		System.out.println("After changing name of e1: "+e1.getName());
	}
}