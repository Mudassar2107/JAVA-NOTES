//Jump(continue) Statements example
public class Example11
{
	public static void main(String[] args)
	{
		for(int i=1; i<=2; i++)
		{
			for(int j=i; j<=5; j++)
			{
				if(j==4)
				{
					continue;
				}
				System.out.println(j);
			}
		}
			
	}
}