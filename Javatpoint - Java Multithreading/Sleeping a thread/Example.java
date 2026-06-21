//Example of sleep method in java
class Example extends Thread
{
	public void run()
	{
		for(int i=1; i<5; i++)
		{
			try{Thread.sleep(500);} catch(InterruptedException e) {System.out.println(e);}
			System.out.println(i);
		}
	}
	
	public static void main(String[] args)
	{
		Example e1 = new Example();
		Example e2 = new Example();
		
		e1.start();
		e2.start();
	}
}