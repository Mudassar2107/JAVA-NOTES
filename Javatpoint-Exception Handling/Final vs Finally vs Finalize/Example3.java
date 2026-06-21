//Java finalize Example
public class Example3
{
	public static void main(String[] args)
	{
		Example3 obj = new Example3();
		//printing the hascode
		System.out.println("Hascode is: " + obj.hashCode());
		obj = null;
		//calling the garbage collector using gc()
		System.gc();
		System.out.println("End of the garbage collection");
	}
	
	//defining the finalize method
	protected void finalize()
	{
		System.out.println("Called the finalize() method");
	}
}