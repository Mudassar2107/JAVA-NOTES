//String class getBytes() Method Example
public class Example1
{
	public static void main(String[] args)
	{
		String s1 = "ABDEFG";
		byte[] barr = s1.getBytes();
		for(int i=0; i<barr.length; i++)
		{
			System.out.println(barr[i]);
		}
	}
}