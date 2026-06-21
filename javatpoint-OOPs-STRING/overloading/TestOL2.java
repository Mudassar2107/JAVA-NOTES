class Adder
{
	static int add(int a,int b)
	{return a+b;}
	static double add(double a,double b)
	{return a+b;}
	
}
class TestOL2
{
	public static void main(String[] args)
	{
		System.out.println(Adder.add(99,58));
		System.out.println(Adder.add(78.2,63.6));
	}
}