//Case 4: Continue statement inside Inner loop(Nested Loop)
public class Example9
{
	public static void main(String[] args)
	{
		for(int i=1; i<=4; i++)
		{
			for(int j=1; j<=3; j++)
			{
				if(i==3 && j==4)
				{
					continue;
				}
				System.out.println(i+ " * " +j);
			}
		}
	}
}