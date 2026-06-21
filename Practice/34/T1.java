public class T1
{
	public static void main(String[] args)
	{
		int balance = 8000;
		int withdrawlAmount = 12000;
		try
		{
			if(balance < withdrawlAmount)
			throw new ArithmeticException("insufficient balance");
			balance = balance - withdrawlAmount;
			System.out.println("transaction successfully completed");
		}
		catch(ArithmeticException x)
		{
			System.out.println("Exception: "+x.getMessage());
		}
		System.out.println("Program continue..");
	}
}