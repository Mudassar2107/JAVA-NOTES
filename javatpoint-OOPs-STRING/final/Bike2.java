//Q) What is final parameter?
//If you declare any parameter as final, you cannot change the value of it.
class Bike2
{
	int cube(final int n)
	{
		n=n+5; // can't be changeed as n is final
		n*n*n;
	}
	public static void main(String[] args)
	{
		Bike2 b = new Bike2();
		//b.cube();
		b.cube(2);
	}
}