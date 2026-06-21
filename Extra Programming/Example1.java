//product of n numbers
public class Example1
{
	public static void main(String[] args)
	{
		int p = productOfNnumbers(5);
		System.out.println(p);
	}
	static int  productOfNnumbers(int n)
	{
		int product = 1;
		for(int i=1; i<=n; i++)
		{
			product=product*i;
		}
		return product;
	}
}