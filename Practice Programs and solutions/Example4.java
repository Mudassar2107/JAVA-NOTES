//Find greater between two numbers
import java.util.Scanner;
public class Example4
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter two numbers");
		int a,b;
		a = scan.nextInt();
		b = scan.nextInt();
		
		if(a>b)
			System.out.println(a+" is greater");
		else if(b>a)
			System.out.println(b+" is greater");
		else
			System.out.println(a+" and "+b+" are equal");
	}
}