//3) this() : can be used to invoke current class constructor
//Calling default constructor from parameterized constructor:
class A2
{
	A2()
	{System.out.println("default constructor");}
	A2(int x)
	{
		this();
		System.out.println(x);
		//X this();
	}
}
public class Example5
{
	public static void main(String[] args)
	{
		A2 a = new A2(6);
	}
}