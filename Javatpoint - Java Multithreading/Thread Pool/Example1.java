//Example of Java Thread Pool
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Example implements Runnable
{
	private String message;
	public Example(String s)
	{
		this.message = s;
	}
	
	public void run()
	{
		System.out.println(Thread.currentThread().getName()+ "(Start) message = " +message);
		processmessage(); //call processmessage method sleeps the thread for 2sec.
		System.out.println(Thread.currentThread().getName()+ " (End)"); //prints thread name
	}	
		private void processmessage()
		{
			try{Thread.sleep(2000);} catch(InterruptedException e) {e.printStackTrace();}
		}
}

public class Example1
{
	public static void main(String[] args)
	{
		ExecutorService executor = Executors.newFixedThreadPool(5); //creating a pool of 5 threads
		for(int i=0; i<10; i++)
		{
			Runnable worker = new Example("" + i);
			executor.execute(worker); //calling execute method of ExecutorService
		}
		
		executor.shutdown();
		while (!executor.isTerminated()) { }
		
		System.out.println("Finished all threads");
	}
}