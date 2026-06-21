// java program to demonstrate that a child thread
// gets same priority as present
import java.lang.*;

class T1 extends Thread
{
	public void run()
	{
		System.out.println("Inside run method");
	}
	
	public static void main(String[] agrs)
	{
		// main thread priority is 6 now
		Thread.currentThread().setPriority(6);
		
		System.out.println("main thread priority : " 
		+ Thread.currentThread().getPriority());
		
		T1 x = new T1();
		
		// x thread is child o main thread
		// so x thread will also have priority 6.
		System.out.println("x thread priority : "
		+ x.getPriority());
	}
}