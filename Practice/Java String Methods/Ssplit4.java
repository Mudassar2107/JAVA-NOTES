public class Ssplit4
{
	public static void main(String[] args)
	{
		String s = "My name is Mudassar";
		// regular expression is a whiespace here
		String [] arr = s.split(" ");
		
		for(String x : arr)
		System.out.println(x);
	}
}