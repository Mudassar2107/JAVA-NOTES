//How to perform single task by multiple threads?
//Program of performing single task by multiple threads
class Example1 extends Thread
{
	public void run()
	{
		System.out.println("performing task one");
	}
	
	public static void main(String[] args)
	{
		Example1 e1 = new Example1();
		Example1 e2 = new Example1();
		Example1 e3 = new Example1();
		
		e1.start();
		e2.start();
		e3.start();
	}
}