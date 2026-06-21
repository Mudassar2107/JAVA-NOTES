//3) this() : can be used to invoke current class constructor
//Calling parameterized constructor from default constructor:
class A3
{
	A3()
	{
		this(7);
		System.out.println("Calling parameterized constructor");
	}
	A3(int x)
	{
		System.out.println(x);
	}
}
public class Example6
{
	public static void main(String[] args)
	{
		A3 a = new A3();
	}
}