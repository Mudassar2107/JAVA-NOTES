public class Smtchs
{
	public static void main(String[] args)
	{
		String s = "Where were you";
		
		System.out.println("Regex: (.*)Where(.*) matches string? " );
		System.out.println(s.matches("(.*)Where(.*)"));
		
		System.out.println("Regex: (.*)Wher(.*) matches string? " );
		System.out.println(s.matches("(.*)Wher(.*)"));
		
		System.out.println("Regex: (.*)you matches string? " );
		System.out.println(s.matches("(.*)you"));
	}
}