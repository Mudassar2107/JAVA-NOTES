//Overloading
class A
{
	static int add(int x, int y)
	{
		return x+y;
	}
}
class B extends A
{
	static int add(int x, int y, int z)
	{
		return x+y+z;
	}
}
public class OverloadingExample
{
	public static void main(String[] args)
	{
		//System.out.println(A.add(99,11));
		System.out.println(B.add(99,11));
		System.out.println(B.add(99,11,20));
	}
}