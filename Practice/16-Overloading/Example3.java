//1) Method Overloading: changing no. of arguments
class Adder1
{
	static int add(int a, int b)
		{
			return a+b;
		}
		static int add(int x, int y, int z)
		{
			return x+y+z;
		}
}
public class Example3
{
	public static void main(String[] args)
	{
		System.out.println(Adder1.add(22,33));
		System.out.println(Adder1.add(22,33,40));
	}
}