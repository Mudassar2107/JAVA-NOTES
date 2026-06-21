// charAt(int index) xample
public class CharAte
{
	public static void main(String[] args)
	{
	String s = "Welcome to string handling tutorial";
	// this will return the 1st char of the string
	char c1 = s.charAt(0);
	
	// this will return the 6th char of the string
	char c2 = s.charAt(5);
	
	// this will return the 12th char of the string
	char c3 = s.charAt(11);
	
	// this will return the 21st char of the string
	char c4 = s.charAt(20);
	
	// printing the values
	System.out.println("Character at 0 index is: "+c1);
	System.out.println("Character at 5th index is: "+c2);
	System.out.println("Character at 11th index is: "+c3);
	System.out.println("Character at 20th index is: "+c4);
	}
	
}