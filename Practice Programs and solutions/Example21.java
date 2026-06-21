//Write a java program to check whether a given number is even or odd.
import java.util.Scanner;
public class Example21
{
	public static void main(String[] args)
	{
		System.out.println("Enter a number");
	Scanner scan = new Scanner(System.in);
	int v = scan.nextInt();
	
	if(v%2==0)
		System.out.println(v +" is even");
	else
		System.out.println(v +" is odd");
	}
}