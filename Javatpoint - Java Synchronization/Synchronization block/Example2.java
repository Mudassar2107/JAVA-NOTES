//synchronized Block Example Using Anonymous Class
class Sender
{
	public void senderMsg(String msg)
	{
		System.out.println("\nSending s Message: "  + msg);
		try
		{
			Thread.sleep(1000);
		}
		catch(Exception e)
		{
			System.out.println("Thread interrupted.");
		}
		System.out.println("\n" + msg + "Sent");
	}
}

//A sender class for sending a message using thread
class SenderThreads extends Thread
{
	private String msg;
	Sender sd;
	
	// receiver method to receive a message object and a message to be sent
	SenderThreads(String m, Sender obj)
	{
		msg=m;
		sd=obj;
	}	
		
		public void run()
		{
			//checks that only one thread sends a message at a time.
			synchronized(sd)
			{
				//synchronizing the sender object
				sd.senderMsg(msg);
			}
		}
}

public class Example2
{
	public static void main(String[] args)
	{
		Sender sender = new Sender();
		SenderThreads sender1 = new SenderThreads("Hole " ,sender);
		SenderThreads sender2 = new SenderThreads("Welcome to Javatpoint website " ,sender);
		
		//start two threads of SenderThreads type
		sender1.start();
		sender2.start();
		
		//wait for threads to end
		try
		{
			sender1.join();
			sender2.join();
		}
		catch(Exception e)
		{
			System.out.println("Interrupted");
		}
	}
}