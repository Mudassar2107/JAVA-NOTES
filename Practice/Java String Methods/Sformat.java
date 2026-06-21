public class Sformat
{
	public static void main(String[] args)
	{
		String s = "just a string";
		
		// concatenating string using format
		String formattedString = String.format("My string is %s", s);
		
		// formatting the value passed and concatenating at the same time 
		// %.6f is for having 6 digits in the fractional part
		
		String formattedString2 = String.format("My string is %.6f", 12.020);
		
		System.out.println(formattedString);
		System.out.println(formattedString2);
	}
}