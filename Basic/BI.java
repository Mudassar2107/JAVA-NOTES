// Java Example to break integer into digits.
import java.util.Scanner;
public class BI
{
	public static void main(String[] args)
	{
		int num,temp,digit,count = 0;
		
		// getting the number from user
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any number:");
		num = s.nextInt();
		s.close();
		
		// making a copy of the input number
		temp = num;
		
		// counting digits in the input number
		while(num > 0)
		{
			num = num/10;
			count++;
		}
		while(temp > 0)
		{
			digit = temp%10;
			System.out.println("Digit at place "+count+" is: "+digit);
			temp = temp/10;
			count--;
		}
	}
}