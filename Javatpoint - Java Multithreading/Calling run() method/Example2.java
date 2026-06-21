//Problem if you direct call run() method
public class Example2 extends Thread
{
	public void run()
	{
		for(int i=1; i<5; i++)
		{
			try{Thread.sleep(500);} catch(InterruptedException e){System.out.println(e);}
			System.out.println(i);
		}
	}
	
	public static void main(String[] args)
	{
		Example2 e2 = new Example2();
		e2.run();
		e2.run();
	}
}