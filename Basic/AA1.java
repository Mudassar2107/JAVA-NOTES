// Calculate average of numbers entered by user.
import java.util.Scanner;

public class AA1
{
	public static void main(String[] args)
	{
		System.out.println("How many numbers you want to enter?");
		Scanner scan = new Scanner(System.in);
		int x = scan.nextInt();
		// decaling array of n elements, the value
		// of x is provided by the user
		
		double[] arr = new double[x];
		double total = 0;
		
		for(int i=0; i<arr.length; i++)
		{
			System.out.println("Enter Element NO. "+(i+1)+": ");
			arr[i] = scan.nextDouble();
		}
		scan.close();
		for(int i=0; i<arr.length; i++)
		{
			total = total = arr[i];
		}
		
		double avg = total/arr.length;
		
		System.out.format("The average is: %.3f",avg);
	}
}