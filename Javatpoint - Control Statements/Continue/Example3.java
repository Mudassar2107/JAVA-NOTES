//Java Continue Statement in while loop.
public class Example3
{
	public static void main(String[] args)
	{
		int i=1;
		while(i<=10)
		{
			if(i==6)
			{
				i++;
				continue;
			}
			System.out.print(" "+i);
			i++;
		}
	}
}