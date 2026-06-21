//  Program to find ASCII code of a character
public class As
{
	public static void main(String[] args)
	{
		char ch = 'O';
		int asciiCode = ch;
		// type casting chas as int
		int asciiValue = (int)ch;
		
		System.out.println("ASCII value of "+ch+" is: " +asciiCode);
		System.out.println("ASCII value of "+ch+" is: " +asciiValue);
	}
}