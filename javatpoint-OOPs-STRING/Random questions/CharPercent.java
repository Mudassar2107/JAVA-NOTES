//Java program to find the percentage of uppercase, lowercase, digits and special characters in a string
import java.text.DecimalFormat;

public class CharPercent
{
	static void charPercent(String input)
	{
		int totalChar = input.length();
		int upperCase = 0;
		int lowerCase = 0;
		int digits = 0;
		int others = 0;
		for(int i=0; i<input.length();i++)
		{
			char ch = input.charAt(i);
			if(Character.isUpperCase(ch))
			{
				upperCase++;
			}
			else if(Character.isLowerCase(ch))
			{
				lowerCase++;
			}
			else if(Character.isDigit(ch))
			{
				digits++;
			}
			else
			{
				others++;
			}
		}	
			double upperCaseLetterPercentage = (upperCase * 100)/totalChar;
			double lowerCaseLetterPercentage = (lowerCase * 100)/totalChar;
			double digitsLetterPercentage = (digits * 100)/totalChar;
			double otherLetterPercentage = (others * 100)/totalChar;
			
			DecimalFormat format = new DecimalFormat("##.##");
			
			System.out.println("In '" + input + "' : ");
			System.out.println("Uppercase letters are " + format.format(upperCaseLetterPercentage) + "% ");
			System.out.println("Lowercase letters are " + format.format(lowerCaseLetterPercentage) + "% ");
			System.out.println("Digits Are " + format.format(digitsLetterPercentage) + "% ");
			System.out.println("Other Characters Are " + format.format(otherLetterPercentage) + "% ");
	}
	
	public static void main(String[] args)
	{
		charPercent("India is my country 100%");
	}
}