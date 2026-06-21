//Java if-else-if ladder Statement
public class Example5
{
	public static void main(String[] args)
	{
		int marks = 98;
		if(marks<50)
		{
			System.out.println("fail");
		}
		else if(marks>=50 && marks<60)
		{
			System.out.println("D grade");
		}
		else if(marks>=65 && marks<70)
		{
			System.out.println("C grade");
		}
		else if(marks>=75 && marks<80)
		{
			System.out.println("B grade");
		}
		else if(marks>=85 && marks<90)
		{
			System.out.println("A grade");
		}
		else if(marks>=95 && marks<100)
		{
			System.out.println("A+ grade");
		}
		else
		{
			System.out.println("Invalid");
		}
	}
}