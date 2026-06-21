public class Example1
{
	private static int y;
	static
	{
		System.out.println("Static Initialization Block: y = "+y);
		y=32;
	}
	//Example1.y;
	public static void main(String[] args)
	{
		//Example1.y;
	}
}