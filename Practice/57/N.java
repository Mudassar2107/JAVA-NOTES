// when we take inner class as static member.
// inner class can be public,protected and default but it cannot be a private class.
class Outer
{
	static int a=1000;
	static class Inner
	{
		void if1()
		{
			System.out.println("if1()"+a);
		}
	}
}

public class N
{
	public static void main(String []args)
	{
		Outer.Inner x = new Outer.Inner();
		x.if1();
	}
}