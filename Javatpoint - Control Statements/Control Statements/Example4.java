//4. Nested if-statement example
public class Example4
{
	public static void main(String[] args)
	{
		String address = "Kolkata, India";
		if(address.endsWith("India"))
		{
			if(address.contains("Delhi"))
			{
				System.out.println("Your city is Delhi");
			}
			else if(address.contains("Noida"))
			{
				System.out.println("Your city is Noida");
			}
			else
			{
				System.out.println(address.split(",")[0]);
			}
		}else
			{
				System.out.println("You are not living in India");
			}
	}
}