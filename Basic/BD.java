//  Binary to Decimal conversion using Integer.parseInt() method.
import java.util.Scanner;
public class BD
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a binary number:");
		String binaryString = s.nextLine();
		System.out.println("Ontput:"+Integer.parseInt(binaryString,2));
	}
}