//Java throw Example
public class Example1
{
	public static void checkNum(int num)
	{
		if(num < 1)
		{
			throw new ArithmeticException("\nNumber is negative, cannot calculate square");
		}
		else 
		{
			System.out.println("Square of" + num + "is" +(num*num));
		}
	}
	
	public static void main(String[] args)
	{
		Example1 obj = new Example1();
		obj.checkNum(-6);
		System.out.println("Java throw Example");
	}
}