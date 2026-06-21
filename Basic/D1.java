// Sample solution using input from the user:
import java.util.Scanner;
public class D1
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter 1st number: ");
		int x = s.nextInt();
		System.out.println("Enter 2nd number: ");
		int y = s.nextInt();
		int d = (x/y);
		System.out.println();
		System.out.println("Output: "+d);
	}
}