//Example of Shutdown Hook by annonymous class:
public class Example2
{
	public static void main(String[] args) throws Exception
	{
		Runtime r = Runtime.getRuntime();
		
		r.addShutdownHook(new Thread()
		{
			public void run()
			{
				System.out.println("Shutdown hook task completed..");
			}
		}
		);
		
		System.out.println("Now main sleeping..press ctrl+c to exit");
		try{Thread.sleep(10000);} catch(Exception e) {}
	}
}