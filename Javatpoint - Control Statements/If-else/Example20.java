//Program to Check for Even or Odd Number
//Taking input from user
import java.util.*;
public class Example20
{
	public static void main(String[] args)
	{
		int n;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value of n");
		n = sc.nextInt();
		
		if(n%2==0)
		{
			System.out.println("Number is even");
		}
		else
		{
			System.out.println("Number is odd");
		}
	}
}