//Java Break Statement in do-while loop
public class Example5
{
	public static void main(String[] args)
	{
		int i=1;
		do
		{
			if(i==5)
			{
				i++;
				break;
			}
			System.out.print(" "+i);
			i++;
		}
		while(i<=10);
	}
}