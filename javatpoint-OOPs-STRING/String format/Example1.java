//Java String format() method example 1
public class Example1
{
	public static void main(String[] args)
	{
		String name = "Arman";
		String sf1 = String.format("name is %s",name);
		String sf2 = String.format("value is %f",32.33434);
		String sf3 = String.format("value of %32.12f",32.33434);
		
		System.out.println(sf1);
		System.out.println(sf2);
		System.out.println(sf3);
	}
}