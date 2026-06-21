// java program to read some values using scanner
// class and print their mean.
import java.util.*;

public class E3
{
	public static void main(String[] args)
	{
		// declare an obj and initialize with 
		// predefined standard input obj
		Scanner sc = new Scanner(System.in);
		
		// initialize sum and count of input elements
		int sum = 0, count = 0;
		
		// check if an int value is available
		while (sc.hasNextInt())
		{
			// read an int value
			int num = sc.nextInt();
			sum += num;
			count++;
		}
		int mean = sum / count;
		System.out.println("Mean: " + mean);
	}
}