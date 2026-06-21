class IEIS
{
	public static void main(String[] args)
	{
		int y = 1300;
		if (y < 100 && y >= 1)
		{
		   System.out.println("its a 2 digit number");
		}
		else if (y < 1000 && y >= 100)
		{
			System.out.println("its a 3 digit number");
		}
		else if (y < 10000 && y >= 1000)
		{
			System.out.println("its a 4 digit number");
		}
		else if (y < 100000 && y >= 10000)
		{
			System.out.println("its a 5 digit number");
		}
		else
		{
			System.out.println("number is not btwn 1 & 99999");
		}
	}
}