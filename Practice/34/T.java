// throw and throws example
public class T
{
	public static void main(String[] args)
	{
		int balance = 8000;
		int withdrawlAmount = 10000;
		
		if (balance < withdrawlAmount)
		throw new ArithmeticException("insufficient balance");
		
		balance = balance-withdrawlAmount;
		System.out.println("transaction scuuessfully complete");
		System.out.println("Program continue..");
	}
}