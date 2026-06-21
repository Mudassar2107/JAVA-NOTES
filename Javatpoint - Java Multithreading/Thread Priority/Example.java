//Example of priority of a Thread:
class Example extends Thread
{
	public void run()
	{
		System.out.println("running thread name is: "+Thread.currentThread().getName());
		
		System.out.println("running thread priority is: "+Thread.currentThread().getPriority());
	}
	
	public static void main(String[] args)
	{
		Example e1 = new Example();
		Example e2 = new Example();
		
		e1.setPriority(Thread.MIN_PRIORITY);
		e2.setPriority(Thread.MAX_PRIORITY);
		
		e1.start();
		e2.start();
	}
}