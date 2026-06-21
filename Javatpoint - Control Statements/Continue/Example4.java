//Java Continue Statement in do-while loop
public class Example4
{
	public static void main(String[] args)
	{
		int i=1;
		do
		{
			if(i==6)
			{
				i++;
				continue;
			}
			System.out.print(" "+i);
			i++;
		}
		while(i<=10);
	}
}