//Java String split() method example
public class Example1
{
	public static void main(String[] args)
	{
		String s1 = "java string split method by javatpoint.";
		String[] words = s1.split("\\s"); // splits the string based on whitespace
		//usinf foreach loop to print elements of string array
		for(String w:words)
		{
			System.out.println(w);
		}
	}
}