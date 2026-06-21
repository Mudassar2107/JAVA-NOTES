//2) Method Overloading: changing data type of arguments
class Adder2
{
	static int add(int x, int y)
	{
		return x+y;
	}
	static double add(double x, double y)
	{
		return x+y;
	}
}

public class Example4
{
	public static void main(String[] args)
	{
		System.out.println(Adder2.add(60,50));
		System.out.println(Adder2.add(60.2,50.3));
	}
}