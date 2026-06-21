public class Example7
{
	public static void main(String[] args)
	{
		for(int i=1; i<=10; i++)
		{
			if(i == 8)
			{
				//break;
				continue;
			}
			System.out.print(i+" ");
		}
		System.out.println("\nContinue Statement");
	}
}