//Java Switch Statement is fall-through
public class Example4
{
	public static void main(String[] args)
	{
		int number = 20;
		switch(number)
		{
			case 10: System.out.println("10");
			case 20: System.out.println("20");
			case 30: System.out.println("30");
			case 40: System.out.println("40");
			case 50: System.out.println("50");
			default: System.out.println("Not found 0 10 20 30 40 50 60");
		}
	}
}