//How to perform multiple tasks by multiple threads (multitasking in multithreading)
//Program of performing two tasks by two threads
class Simple1 extends Thread
{
	public void run()
	{
		System.out.println("performing task one");
	}
}

class Simple2 extends Thread
{
	public void run()
	{
		System.out.println("performing task two");
	}
}

class Example3
{
	public static void main(String[] args)
	{
		Simple1 t1 = new Simple1();
		Simple2 t2 = new Simple2();
	
		t1.start();
		t2.start();
	}
}