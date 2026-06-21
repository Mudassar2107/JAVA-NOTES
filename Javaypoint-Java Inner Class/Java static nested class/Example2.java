//Java static nested class example with a static method
public class Example2
{
	static int data = 89;
	static class Inner
	{
		static void printMsg(){System.out.println("given data is: "+data);}
	}
	
	public static void main(String[] args)
	{
		//Example2.Inner obj = new Example2.Inner();
		//obj.printMsg();
		//another way to print static nested class
		Example2.Inner.printMsg();
	}
}