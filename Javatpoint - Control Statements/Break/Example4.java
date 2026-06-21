//Java Break Statement in while loop
public class Example4
{
	public static void main(String[] args)
	{
		int i=1;
		while(i<=10)
		{
			if(i==5)
			{
				i++;
				break;
			}
			System.out.print(" "+i);
			i++;
		}
	}
}