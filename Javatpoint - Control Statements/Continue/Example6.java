//Case 1: Continue statement inside for loop
public class Example6
{
	public static void main(String[] args)
	{
		for(int i=1; i<=18; i++)
		{
			if(i==14 || i==17)
			{
				continue;
			}
			System.out.print(i+" ");
		}
	}
}