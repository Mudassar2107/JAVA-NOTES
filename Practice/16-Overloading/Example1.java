//Overloading
class Supercls1
{
	public void f1(int a)
	{
		System.out.println("Class Supercls");
	}
}
class Subcls1 extends Supercls1
{
	public void f1(int b, int c)
	{
		System.out.println("Class Subcls");
	}
}

public class Example1
{
	public static void main(String[] args)
	{
		Subcls1 e1 = new Subcls1();
		e1.f1(7);
		e1.f1(8,2);
	}
}