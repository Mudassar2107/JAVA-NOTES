public class Example5
{
	public static void main(String[] args)
	{
		int i;
		for(i=1; i<=15; i++)
		{
			if(i%2 == 0)
				continue;
			System.out.println(i);
		}
		System.out.println("Rest of the code");
	}
}