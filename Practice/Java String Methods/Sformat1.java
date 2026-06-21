public class Sformat1
{
	public static void main(String[] args)
	{
		String s1 = "cool string";
		String s2 = "55";
		
		// specifying argument positions. %1$ is for the first argument and
		// %2$ is for the 2nd argument
		
		String fs = String.format("My string is: %1$s, %1$s and %2$s", s1, s2);
		System.out.println(fs);
	}
}