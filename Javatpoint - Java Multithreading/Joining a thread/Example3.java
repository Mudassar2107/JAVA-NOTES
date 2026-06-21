//getName(),setName(String) and getId() method:
public class Example3 extends Thread
{
	public void run()
	{
		System.out.println("running..");
	}
	
	public static void main(String[] args)
	{
		Example3 e1 = new Example3();
		Example3 e2 = new Example3();
		
		System.out.println("Name of e1: "+e1.getName());
		System.out.println("Name of e2: "+e2.getName());
		System.out.println("Id of e1: "+e1.getId());
		
		e1.start();
		e2.start();
		
		e1.setName("Adnan");
		e2.setName("Ajaz");
		System.out.println("After changing name of e1: "+e1.getName());
		System.out.println("After changing name of e2: "+e2.getName());
	}
}