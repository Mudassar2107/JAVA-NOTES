public class Example8
{
	public static void main(String[] args)
	{
		int age = 21;
		int weight = 75;
		if(age>16)
		{
			if(weight>65)
			{
				System.out.println("You are eligible to vote");
			}
			else
			{
				System.out.println("You are not eligible to vote");
			}
		}
		else
		{
			System.out.println("Age must be greater than 18");
		}
	}
}