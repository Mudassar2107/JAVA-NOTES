//Blank String
public class Example5
{
	public static void main(String[] args)
	{
		String s1 = " ";
		int size  = s1.length();
		
		if(size == 0)
		{
			System.out.println("The string is empty. \n");
		}
		else if(size > 0 && s1.trim().isEmpty())
		{
			System.out.println("The string is blank. \n");
		}
		else
		{
			System.out.println("The string is not empty. \n");
		}
		
		s1 = "Welcome to Javatpoint";
		
		size = s1.length();
		
		if(size == 0)
		{
			System.out.println("The string is empty. \n");
		}
		else if(size > 0 && s1.trim().isEmpty())
		{
			System.out.println("The string is blank. \n");
		}
		else
		{
			System.out.println("The string is not empty. \n");
		}
	}
}