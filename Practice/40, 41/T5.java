// an alternative implementation to demonstrate
// that we can use synchronized with method also.
class Sender
{
	public synchronized void send(String msg)
	{
		System.out.println("Sending\t"  + msg );
		try
		{
			Thread.sleep(1000);
		}
		catch(Exception x)
		{
			System.out.println("Thread interrupted.");
		}
		System.out.println("/n"  + msg + "Sent");
	}
}