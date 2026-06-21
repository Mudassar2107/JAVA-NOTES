//Example 3: Throwing User-defined Exception
class UserDefinedException extends Exception
{
	public UserDefinedException(String str)
	{
		//calling constructor of parent Exception
		super(str);
	}
}

public class Example3
{
	public static void main(String[] args)
	{
		try
		{
			throw new UserDefinedException("This is user-defined exception");
		}
		catch(UserDefinedException ude)
		{
			System.out.println("Caught the exception");
			//print the message from MyException obj
			System.out.println(ude.getMessage());
		}
	}
}