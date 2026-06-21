// java program demonstrate requesting
// jvm to run gc
public class GC
{
	public static void main(String[] args) throws InterruptedException
	{
		GC g1 = new GC();
		GC g2 = new GC();
		
		// nullifying the reference variable
		g1=null;
		
		// requesting jvm for running gc
		System.gc();
		
		// nullifying the reference variable
		g2=null;
		
		// requesting jvm for running gc
		Runtime.getRuntime().gc();
	}
	
	// finaize method is called on obj once
	// before gc it
	protected void finaize() throws Throwable
	{
		System.out.println("garbage collector called");
		System.out.println("object garbage collected : " + this);
	}
}