//Case 2: Continue statement inside while loop
public class Example7
{
	public static void main(String[] args)
	{
		//int count = 25;
		int count = 1;
		
		while(count<=31)
		{
			if(count == 26 || count == 30)
			{
				count++;
				continue;
			}
			System.out.print(count+" ");
			count++;
		}
	}
}