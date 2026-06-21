public class T6
{
	static void checkAge(int age) throws ArithmeticException
	{
		if (age < 20)
		{
			throw new ArithmeticException("Access denied - You must be at least 20 years old.");		
		}
		else 
		{
			System.out.println("Access granted - You are old enough!");
		}
	}
	
	public static void main(String[] args)
	{
		checkAge(10); 
	}
}