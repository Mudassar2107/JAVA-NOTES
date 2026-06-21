//Simple Example of garbage collection in java
public class Example
{
	public void finalize()
	{
		System.out.println("object is garbage collected");
	}
	
	public static void main(String[] args)
	{
		Example e1 = new Example();
		Example e2 = new Example();
		
		e1 = null;
		e2 = null;
		
		System.gc();
	}
}