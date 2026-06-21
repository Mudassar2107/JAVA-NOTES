//Java throws Example
public class Example2
{
	public static int divideNum(int m, int n)throws ArithmeticException
	{
		int div = m/n;
		return div;
	}
	
	public static void main(String[] args)
	{
		Example2 obj = new Example2();
		try
		{
			System.out.println(obj.divideNum(89,0));
		}
		catch(ArithmeticException e)
		{
			System.out.println("\nNumber cannot be divided by 0");
		}
		
		System.out.println("Java throw Example");
	}
}