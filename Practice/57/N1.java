// when we take inner class as instance member.
class Outer1
{
	int z=100;
     class Inner1
	{
		void if1()
		{
			System.out.println("if1()"+x);
		}
	}
}

public class N1
{
	public static void main(String []args)
	{
		Outer1 y = new Outer1();
		Outer1.Inner1 x = y.new Inner1();
		x.if1();
	}
}