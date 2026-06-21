public class Example
{
	private int x;
	{
		System.out.println("Initialization Block: x = "+x);
		x=10;
	}
	public Example()
	{
		System.out.println("Constructor:x = "+x);
	}
	public static void main(String[] args)
	{
		Example e1 = new Example();
		Example e2 = new Example();
	}
}