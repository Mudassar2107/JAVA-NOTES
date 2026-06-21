public class Sformat2
{
	public static void main(String[] args)
	{
		int x = 77;
		// left padding an int no. with 0's and converting it
		// into a string using java string format() methof.
		
		String formattedString = String.format("%05d", x);
		System.out.println(formattedString);
	}
}