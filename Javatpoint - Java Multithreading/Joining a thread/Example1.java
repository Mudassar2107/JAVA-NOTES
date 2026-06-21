//Example of join() method
public class Example1 extends Thread
{
	public void run()
	{
		for(int i=1; i<5; i++)
		{
			try
			{
				Thread.sleep(500);
			}
			catch(Exception e){System.out.println(e);}
			System.out.println(i);
		}
	}
	
	public static void main(String[] args)
	{
		Example1 e1 = new Example1();
		Example1 e2 = new Example1();
		Example1 e3 = new Example1();
		
		e1.start();
		try
		{
			e1.join();
		}
		catch(Exception e){System.out.println(e);}
		
		e2.start();
		e3.start();
	}
}