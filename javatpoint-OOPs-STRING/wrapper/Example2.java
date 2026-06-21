// java program to convert obj into primitives
// unboxing example of integer into int
public class Example2
{
	public static void main(String[] args)
	{
		// converting integer to int
		Integer a = new Integer(50);
		int i = a.intValue(); // converting integer to int explicitly
		int j = a; // unboxing now compiler will write a.intValue() internally
		
		System.out.println(a+" "+i+" "+j);
	}
}