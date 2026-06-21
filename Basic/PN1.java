// Check whether the input number(entered by user) is positive or negative.
import java.util.Scanner;
public class PN1
{
	public static void main(String[] args)
	{
		int y;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number you want to check:");
		y = s.nextInt();
		s.close();
		if(y>0)
		{
			System.out.println(y+"is a positive number");
		}
		else if(y<0)
		{
			System.out.println(y+"is a negative number");
		}
		else
		{
			System.out.println(y+"is neither positive nor negative");
		}	
	}
}