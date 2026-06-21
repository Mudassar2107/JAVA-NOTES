//WAP to find the larger of three numbers
import java.util.*;
public class Example19
{
	public static void main(String[] args)
	{
		int e,d,f;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value of e");
		e = sc.nextInt();
		
		System.out.println("Enter the value of d");
		d = sc.nextInt();
		
		System.out.println("Enter the value of f");
		f = sc.nextInt();
		
		if(e>d)
		{
			if(e>f)
			{
				System.out.println("e is greater number");
			}
			else
			{
				System.out.println("f is greater number");
			}
		}
		else if(d>f)
		{
			System.out.println("d is greater number");
		}
		else
		{
			System.out.println("f is greater number");
		}
	}
}