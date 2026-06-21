//Java static nested class example with instance method
class Example1
{
	static int data = 68;
	static class Inner
	{
		void printMsg()
		{System.out.println("data is: "+data);}
	}
	
	public static void main(String[] args)
	{
		Example1.Inner obj = new Example1.Inner();
		obj.printMsg();
	}
}