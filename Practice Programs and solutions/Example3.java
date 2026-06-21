//Calculate area of rectangle
import java.util.Scanner;
public class Example3
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter length and breadth of a rectangle");
		int l = scan.nextInt();
		int b = scan.nextInt();
		int area = l*b;
		System.out.println("Area of a rectangle: "+area);
	}
}