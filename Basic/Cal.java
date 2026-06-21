//  Program to make a calculator using switch case in Java.
import java.util.Scanner;

public class Cal
{
	public static void main(String[] args)
	{
		double num1,num2;
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter first number:");
		
		// we are using data type double so that user
		// can enter integer as well as floating point
		// vlaue
		num1 = scan.nextDouble();
		System.out.println("Enter second number:");
		num2 = scan.nextDouble();
		
		System.out.println("Enter an operator (+,-,*,/); ");
		char operator = scan.next().charAt(0);
		
		scan.close();
		double output;
		
		switch(operator)
		{
			case '+':
			output= num1+num2;
			break;
			
			case '-':
			output= num1-num2;
			break;
			
			case '*':
			output= num1*num2;
			
			case '/':
			output= num1/num2;
			break;
			
			// if user enters any other operator or char apart from
			// (+ * - /) then display an error message to user.
			
			default:
			System.out.println("You have entered wrong operator");
			return;
			
		}
		System.out.println(num1+" "+operator+" "+num2+": "+output);
	}
}