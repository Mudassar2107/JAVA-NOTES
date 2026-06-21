// You can also use the modulus operator in finding whether a number is even or odd.
public class Mod1
{
	public static void main(String[] args)
	{
		int x = 32232;
		isEvenNumber(x);
	}
	public static boolean isEvenNumber(int x)
	{
		if(x%2 ==0)
		{
			System.out.println("Input is an even number");
			return true;
		}
		else
		{
			System.out.println("Input is a odd number");
			return false;
		}
	}
}