//WAP to find the larger of two number
//Taking input user
import java.util.*;
public class Example17
{
	public static void main(String[] args)
	{
		int x,y;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of x");
		x = sc.nextInt();
		
		System.out.println("Enter the value of y");
		y = sc.nextInt();
		
		if(x>y)
		{
			System.out.println("x is greater number");
		}
		else
		{
			System.out.println("y is greater number");
		}
	}
}