// multiplication of two nunbers
import java.util.Scanner;

 public class M
 {
	public static void main(String[] args)
	{
		// this reads the inout provided by user
		// using kb
		Scanner s = new Scanner(System.in);
		System.out.println("Enter 1st number: ");
		
		// this method reads the number provided using kb
		int n1 = s.nextInt();
		
		System.out.println("Enter 2nd number: ");
		int n2 = s.nextInt();
		
		// closig scanner 
		s.close();
		
		// calculating product of two numbers
		int product = n1*n2;
		
		// displaying the multiplication result
		System.out.println("Output: "+product);
	}
 }