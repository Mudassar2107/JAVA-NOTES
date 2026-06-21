class Adder
{
	static int add(int a,int b)
	{return a+b;}
	static int add(int a,int b,int c)
	{return a+b+c;}
	
}
class TestOL
{
	public static void main(String[] args)
	{
		System.out.println(Adder.add(99,58));
		System.out.println(Adder.add(78,63,98));
	}
}