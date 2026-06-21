// Program to read the number entered by user.
import java.util.Scanner;

public class Rd
{
	public static void main(String[] args)
	{
		// this reads the input provided by user
		// using kb
		Scanner r = new Scanner(System.in);
		System.out.println("Enter any number: ");
		
		// this method reads the number provided using kb
		int x = r.nextInt();
		
		// closing scanner
		r.close();
		
		// displaying the number
		System.out.println("The number entered by user: "+x);
	}
}