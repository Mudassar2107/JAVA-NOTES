//3) Java final class
final class Nike
{}

public class Example3 extends Nike
{
	void shoeType()
	{
		System.out.println("Sneaker Shoe");
	}
	public static void main(String[] args)
	{
		Example3 e3 = new Example3();
		e3.shoeType();
	}
}